package com.procergs.apm.domain.professor;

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

@Entity
@Table(name = "TB_PROFESSOR")
@Getter
@Setter
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class ProfessorEntity extends AuditableEntity<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_professor")
    @SequenceGenerator(name = "seq_professor", sequenceName = "SEQ_PROFESSOR", allocationSize = 1)
    @Column(name = "ID_PROFESSOR")
    private Long id;

    @Column(name = "NOME", nullable = false, length = 100)
    private String nome;

    @Column(name = "MATRICULA", nullable = false, length = 20, unique = true)
    private String matricula;

    @Column(name = "EMAIL", length = 100)
    private String email;

    @Column(name = "ESPECIALIDADE", length = 50)
    private String especialidade;
}