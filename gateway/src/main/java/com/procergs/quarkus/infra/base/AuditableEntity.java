package com.procergs.quarkus.infra.base;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class AuditableEntity<I> {

    @JsonIgnore
    private Long usuarioAtualizacao;

    @JsonIgnore
    private LocalDateTime dataAtualizacao;

    @JsonIgnore
    private Long usuarioInclusao;

    @JsonIgnore
    private LocalDateTime dataInclusao;

    @JsonIgnore
    private String ipInclusao;

    @JsonIgnore
    private String ipAtualizacao;

    public abstract I getId();
}
