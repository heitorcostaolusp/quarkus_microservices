package com.procergs.apm.service;

import com.procergs.apm.client.AlunoClient;
import com.procergs.apm.client.ProfessorClient;
import com.procergs.apm.client.TurmaClient;
import com.procergs.apm.domain.aluno.AlunoDto;
import com.procergs.apm.domain.escola.CriarEscolaCompletaDto;
import com.procergs.apm.domain.escola.EscolaCompletaResponseDto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
@Slf4j
public class CriaEscolaSaga {

    @Inject
    @RestClient
    AlunoClient alunoClient;

    @Inject
    @RestClient
    ProfessorClient professorClient;

    @Inject
    @RestClient
    TurmaClient turmaClient;

    public EscolaCompletaResponseDto executar(CriarEscolaCompletaDto request) {
        log.info("Iniciando Saga: Criar Escola Completa - {}", request.getNomeEscola());

        Long professorId = null;
        List<Long> alunosIds = new ArrayList<>();
        Long turmaId = null;

        try {
            // 1. Criar Professor
            log.info("Passo 1: Criando professor");
            Response professorResponse = professorClient.inclui(request.getProfessor());
            professorId = extractId(professorResponse);
            log.info("Professor criado com ID: {}", professorId);

            // 2. Criar Alunos
            log.info("Passo 2: Criando {} alunos", request.getAlunos().size());
            for (AlunoDto aluno : request.getAlunos()) {
                Response alunoResponse = alunoClient.inclui(aluno);
                Long alunoId = extractId(alunoResponse);
                alunosIds.add(alunoId);
                log.info("Aluno criado com ID: {}", alunoId);
            }

            // 3. Criar Turma
            log.info("Passo 3: Criando turma");
            Response turmaResponse = turmaClient.inclui(request.getTurma());
            turmaId = extractId(turmaResponse);
            log.info("Turma criada com ID: {}", turmaId);

            // 4. Sucesso - Retornar resultado
            String mensagem = String.format("Escola '%s' criada com sucesso! Professor: %d, Alunos: %s, Turma: %d", 
                request.getNomeEscola(), professorId, alunosIds, turmaId);
            
            log.info("Saga concluída com sucesso: {}", mensagem);
            return new EscolaCompletaResponseDto(mensagem, request.getNomeEscola(), alunosIds, professorId, turmaId);

        } catch (Exception e) {
            log.error("Erro na Saga, iniciando rollback", e);
            
            // ROLLBACK - Compensação
            StringBuilder rollbackLog = new StringBuilder("Rollback executado: ");
            
            try {
                // Rollback Turma
                if (turmaId != null) {
                    turmaClient.exclui(turmaId);
                    rollbackLog.append("Turma ").append(turmaId).append(" removida; ");
                    log.info("Rollback: Turma {} removida", turmaId);
                }

                // Rollback Alunos
                for (Long alunoId : alunosIds) {
                    alunoClient.exclui(alunoId);
                    rollbackLog.append("Aluno ").append(alunoId).append(" removido; ");
                    log.info("Rollback: Aluno {} removido", alunoId);
                }

                // Rollback Professor
                if (professorId != null) {
                    professorClient.exclui(professorId);
                    rollbackLog.append("Professor ").append(professorId).append(" removido; ");
                    log.info("Rollback: Professor {} removido", professorId);
                }

                log.info("Rollback concluído: {}", rollbackLog.toString());

            } catch (Exception rollbackError) {
                log.error("ERRO CRÍTICO durante rollback", rollbackError);
                rollbackLog.append("ERRO NO ROLLBACK: ").append(rollbackError.getMessage());
            }

            throw new RuntimeException("Falha na criação da escola: " + e.getMessage() + ". " + rollbackLog.toString(), e);
        }
    }

    private Long extractId(Response response) {
        String location = response.getHeaderString("Location");
        if (location != null) {
            return Long.parseLong(location.substring(location.lastIndexOf('/') + 1));
        }
        throw new RuntimeException("Não foi possível extrair ID da resposta");
    }
}