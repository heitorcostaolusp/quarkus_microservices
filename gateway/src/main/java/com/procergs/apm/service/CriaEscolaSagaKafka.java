package com.procergs.apm.service;

import com.procergs.apm.domain.escola.CriarEscolaCompletaDto;
import com.procergs.apm.domain.escola.EscolaCompletaResponseDto;
import com.procergs.apm.domain.evento.EscolaSagaEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.eclipse.microprofile.reactive.messaging.Incoming;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@ApplicationScoped
@Slf4j
public class CriaEscolaSagaKafka {

    @Inject
    @Channel("escola-saga-events")
    Emitter<EscolaSagaEvent> sagaEmitter;

    private final ConcurrentHashMap<String, SagaState> sagaStates = new ConcurrentHashMap<>();

    public EscolaCompletaResponseDto executar(CriarEscolaCompletaDto request) {
        String sagaId = UUID.randomUUID().toString();
        log.info("Iniciando Saga Kafka: Criar Escola Completa - {} [{}]", request.getNomeEscola(), sagaId);

        SagaState state = new SagaState(sagaId, request);
        sagaStates.put(sagaId, state);

        // Iniciar saga criando professor
        enviarEvento(sagaId, "CREATE", "PROFESSOR", null, request.getProfessor(), "PENDING", null);

        // Aguardar conclusão (simulado - em produção seria assíncrono)
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        SagaState finalState = sagaStates.get(sagaId);
        if (finalState.isCompleted()) {
            return new EscolaCompletaResponseDto(
                "Escola criada com sucesso via Kafka!",
                request.getNomeEscola(),
                finalState.getAlunosIds(),
                finalState.getProfessorId(),
                finalState.getTurmaId()
            );
        } else {
            throw new RuntimeException("Falha na criação da escola via Kafka: " + finalState.getErrorMessage());
        }
    }

    @Incoming("escola-saga-responses")
    public void processarResposta(EscolaSagaEvent event) {
        log.info("Processando resposta: {} - {} [{}]", event.getEventType(), event.getStatus(), event.getSagaId());

        SagaState state = sagaStates.get(event.getSagaId());
        if (state == null) return;

        if ("SUCCESS".equals(event.getStatus())) {
            processarSucesso(event, state);
        } else {
            processarErro(event, state);
        }
    }

    private void processarSucesso(EscolaSagaEvent event, SagaState state) {
        switch (event.getEntityType()) {
            case "PROFESSOR":
                state.setProfessorId(event.getEntityId());
                // Próximo passo: criar alunos
                for (int i = 0; i < state.getRequest().getAlunos().size(); i++) {
                    enviarEvento(state.getSagaId(), "CREATE", "ALUNO", null, 
                        state.getRequest().getAlunos().get(i), "PENDING", null);
                }
                break;

            case "ALUNO":
                state.getAlunosIds().add(event.getEntityId());
                // Se todos alunos criados, criar turma
                if (state.getAlunosIds().size() == state.getRequest().getAlunos().size()) {
                    enviarEvento(state.getSagaId(), "CREATE", "TURMA", null, 
                        state.getRequest().getTurma(), "PENDING", null);
                }
                break;

            case "TURMA":
                state.setTurmaId(event.getEntityId());
                state.setCompleted(true);
                log.info("Saga {} concluída com sucesso!", state.getSagaId());
                break;
        }
    }

    private void processarErro(EscolaSagaEvent event, SagaState state) {
        log.error("Erro na saga {}: {}", state.getSagaId(), event.getErrorMessage());
        state.setErrorMessage(event.getErrorMessage());
        
        // Iniciar rollback
        iniciarRollback(state);
    }

    private void iniciarRollback(SagaState state) {
        log.info("Iniciando rollback para saga {}", state.getSagaId());

        // Rollback turma
        if (state.getTurmaId() != null) {
            enviarEvento(state.getSagaId(), "DELETE", "TURMA", state.getTurmaId(), null, "ROLLBACK", null);
        }

        // Rollback alunos
        for (Long alunoId : state.getAlunosIds()) {
            enviarEvento(state.getSagaId(), "DELETE", "ALUNO", alunoId, null, "ROLLBACK", null);
        }

        // Rollback professor
        if (state.getProfessorId() != null) {
            enviarEvento(state.getSagaId(), "DELETE", "PROFESSOR", state.getProfessorId(), null, "ROLLBACK", null);
        }
    }

    private void enviarEvento(String sagaId, String eventType, String entityType, Long entityId, Object data, String status, String errorMessage) {
        EscolaSagaEvent event = new EscolaSagaEvent(sagaId, eventType, entityType, entityId, data, status, errorMessage);
        sagaEmitter.send(event);
        log.info("Evento enviado: {} {} [{}]", eventType, entityType, sagaId);
    }

    private static class SagaState {
        private final String sagaId;
        private final CriarEscolaCompletaDto request;
        private Long professorId;
        private final List<Long> alunosIds = new ArrayList<>();
        private Long turmaId;
        private boolean completed = false;
        private String errorMessage;

        public SagaState(String sagaId, CriarEscolaCompletaDto request) {
            this.sagaId = sagaId;
            this.request = request;
        }

        // Getters e Setters
        public String getSagaId() { return sagaId; }
        public CriarEscolaCompletaDto getRequest() { return request; }
        public Long getProfessorId() { return professorId; }
        public void setProfessorId(Long professorId) { this.professorId = professorId; }
        public List<Long> getAlunosIds() { return alunosIds; }
        public Long getTurmaId() { return turmaId; }
        public void setTurmaId(Long turmaId) { this.turmaId = turmaId; }
        public boolean isCompleted() { return completed; }
        public void setCompleted(boolean completed) { this.completed = completed; }
        public String getErrorMessage() { return errorMessage; }
        public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
    }
}