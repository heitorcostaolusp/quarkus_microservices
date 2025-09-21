package com.procergs.apm.domain.escola;

import java.util.List;

public class EscolaCompletaResponseDto {
    
    private String mensagem;
    private String nomeEscola;
    private List<Long> alunosIds;
    private Long professorId;
    private Long turmaId;

    public EscolaCompletaResponseDto(String mensagem, String nomeEscola, List<Long> alunosIds, Long professorId, Long turmaId) {
        this.mensagem = mensagem;
        this.nomeEscola = nomeEscola;
        this.alunosIds = alunosIds;
        this.professorId = professorId;
        this.turmaId = turmaId;
    }

    public String getMensagem() {
        return mensagem;
    }

    public String getNomeEscola() {
        return nomeEscola;
    }

    public List<Long> getAlunosIds() {
        return alunosIds;
    }

    public Long getProfessorId() {
        return professorId;
    }

    public Long getTurmaId() {
        return turmaId;
    }
}