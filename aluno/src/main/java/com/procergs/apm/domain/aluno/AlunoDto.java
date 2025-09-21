package com.procergs.apm.domain.aluno;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonView;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Getter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class AlunoDto {

    public interface AlunoViews {
        interface ListaView {}
        interface ConsultaView {}
        interface IncluiView {}
    }

    @JsonView({ AlunoViews.ConsultaView.class, AlunoViews.ListaView.class })
    private Long id;

    @JsonView({ AlunoViews.ConsultaView.class, AlunoViews.ListaView.class, AlunoViews.IncluiView.class })
    private String nome;

    @JsonView({ AlunoViews.ConsultaView.class, AlunoViews.ListaView.class, AlunoViews.IncluiView.class })
    private String matricula;

    @JsonView({ AlunoViews.ConsultaView.class, AlunoViews.IncluiView.class })
    private LocalDate dataNascimento;

    @JsonView({ AlunoViews.ConsultaView.class, AlunoViews.IncluiView.class })
    private String email;

    @JsonView({ AlunoViews.ConsultaView.class, AlunoViews.IncluiView.class })
    private String telefone;
}
