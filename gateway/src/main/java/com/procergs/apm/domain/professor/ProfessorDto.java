package com.procergs.apm.domain.professor;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonView;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProfessorDto {

    public interface ProfessorViews {
        interface ListaView {}
        interface ConsultaView {}
        interface IncluiView {}
    }

    @JsonView({ ProfessorViews.ConsultaView.class, ProfessorViews.ListaView.class })
    private Long id;

    @JsonView({ ProfessorViews.ConsultaView.class, ProfessorViews.ListaView.class, ProfessorViews.IncluiView.class })
    private String nome;

    @JsonView({ ProfessorViews.ConsultaView.class, ProfessorViews.ListaView.class, ProfessorViews.IncluiView.class })
    private String matricula;

    @JsonView({ ProfessorViews.ConsultaView.class, ProfessorViews.IncluiView.class })
    private String email;

    @JsonView({ ProfessorViews.ConsultaView.class, ProfessorViews.ListaView.class, ProfessorViews.IncluiView.class })
    private String especialidade;
}