package com.procergs.apm.domain.escola;

import com.procergs.apm.domain.aluno.AlunoDto;
import com.procergs.apm.domain.professor.ProfessorDto;
import com.procergs.apm.domain.turma.TurmaDto;
import java.util.List;

public class CriarEscolaCompletaDto {
    
    private String nomeEscola;
    private List<AlunoDto> alunos;
    private ProfessorDto professor;
    private TurmaDto turma;

    public String getNomeEscola() {
        return nomeEscola;
    }

    public void setNomeEscola(String nomeEscola) {
        this.nomeEscola = nomeEscola;
    }

    public List<AlunoDto> getAlunos() {
        return alunos;
    }

    public void setAlunos(List<AlunoDto> alunos) {
        this.alunos = alunos;
    }

    public ProfessorDto getProfessor() {
        return professor;
    }

    public void setProfessor(ProfessorDto professor) {
        this.professor = professor;
    }

    public TurmaDto getTurma() {
        return turma;
    }

    public void setTurma(TurmaDto turma) {
        this.turma = turma;
    }
}