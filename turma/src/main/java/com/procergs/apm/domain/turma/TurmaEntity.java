package com.procergs.apm.domain.turma;

import com.procergs.quarkus.infra.base.AuditableEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.JoinColumn;
import java.util.List;

@Entity
@Table(name = "TB_TURMA")
@Getter
@Setter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class TurmaEntity extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_turma")
    @SequenceGenerator(name = "seq_turma", sequenceName = "SEQ_TURMA", allocationSize = 1)
    @Column(name = "ID_TURMA")
    private Long id;

    @Column(name = "CODIGO", nullable = false, length = 10, unique = true)
    private String codigo;

    @Column(name = "NOME", nullable = false, length = 100)
    private String nome;

    @Column(name = "ID_PROFESSOR")
    private Long professorId;

    @ElementCollection
    @CollectionTable(name = "TB_TURMA_ALUNO", joinColumns = @JoinColumn(name = "ID_TURMA"))
    @Column(name = "ID_ALUNO")
    private List<Long> alunosIds;
}