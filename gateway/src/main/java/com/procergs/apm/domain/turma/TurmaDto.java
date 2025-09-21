package com.procergs.apm.domain.turma;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonView;
import com.procergs.apm.domain.aluno.AlunoDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;

@Getter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class TurmaDto {

    public interface TurmaViews {
        interface ListaView {}
        interface ConsultaView {}
        interface IncluiView {}
    }

    @JsonView({ TurmaViews.ConsultaView.class, TurmaViews.ListaView.class })
    private Long id;

    @JsonView({ TurmaViews.ConsultaView.class, TurmaViews.ListaView.class, TurmaViews.IncluiView.class })
    private String codigo;

    @JsonView({ TurmaViews.ConsultaView.class, TurmaViews.ListaView.class, TurmaViews.IncluiView.class })
    private String nome;

    @JsonView({ TurmaViews.ConsultaView.class, TurmaViews.IncluiView.class })
    @Setter
    private Long professorId;

    @JsonView({ TurmaViews.ConsultaView.class, TurmaViews.IncluiView.class })
    private List<AlunoDto> alunos;

    @JsonView({ TurmaViews.ConsultaView.class, TurmaViews.IncluiView.class })
    @Setter
    private List<Long> alunosIds;
}