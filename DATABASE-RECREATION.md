# Recriação das Tabelas dos Microserviços

## Resumo das Alterações

Todas as tabelas dos microserviços foram refeitas para corresponder às entidades JPA atuais. Os scripts SQL antigos foram substituídos por versões atualizadas que refletem a estrutura correta das entidades.

## Serviços Atualizados

### 1. Serviço Aluno
- **Tabela**: `TB_ALUNO`
- **Sequence**: `SEQ_ALUNO`
- **Campos**:
  - `ID_ALUNO` (PK)
  - `NOME`
  - `MATRICULA` (UNIQUE)
  - `DATA_NASCIMENTO`
  - `EMAIL`
  - `TELEFONE`
  - Campos de auditoria (CTR_*)

### 2. Serviço Professor
- **Tabela**: `TB_PROFESSOR`
- **Sequence**: `SEQ_PROFESSOR`
- **Campos**:
  - `ID_PROFESSOR` (PK)
  - `NOME`
  - `MATRICULA` (UNIQUE)
  - `EMAIL`
  - `ESPECIALIDADE`
  - Campos de auditoria (CTR_*)

### 3. Serviço Escola
- **Tabelas**:
  - `TB_ESCOLA` (principal)
  - `TB_ESCOLA_TURMA` (turmas da escola)
  - `TB_ESCOLA_TURMA_ALUNO` (relacionamento alunos-turmas)
- **Sequences**: `SEQ_ESCOLA`, `SEQ_ESCOLA_TURMA`
- **Relacionamentos**:
  - Escola 1:N Turmas
  - Turma N:M Alunos (via ElementCollection)

### 4. Serviço Turma
- **Tabelas**:
  - `TB_TURMA` (principal)
  - `TB_TURMA_ALUNO` (relacionamento turma-alunos)
- **Sequence**: `SEQ_TURMA`
- **Campos**:
  - `ID_TURMA` (PK)
  - `CODIGO` (UNIQUE)
  - `NOME`
  - `ID_PROFESSOR`
  - Relacionamento N:M com alunos

### 5. Serviço Gateway
- Não possui entidades específicas
- Arquivo mantido para consistência

## Arquivos Criados/Atualizados

### Scripts Individuais por Serviço:
- `aluno/src/main/resources/sql/import.sql`
- `professor/src/main/resources/sql/import.sql`
- `escola/src/main/resources/sql/import.sql`
- `turma/src/main/resources/sql/import.sql`
- `gateway/src/main/resources/sql/import.sql`

### Script Consolidado:
- `recreate-all-tables.sql` (na raiz do projeto)

## Dados de Exemplo

Cada script inclui dados de exemplo para teste:
- 10 alunos
- 10 professores
- 3 escolas
- 6 turmas de escola
- 10 disciplinas/turmas
- Relacionamentos entre alunos e turmas

## Como Executar

### Configuração Automática (Recomendado)
Os microserviços estão configurados para recriar as tabelas automaticamente:
- `quarkus.hibernate-orm.database.generation=drop-and-create`
- `quarkus.hibernate-orm.sql-load-script=sql/import.sql`

Apenas reinicie os serviços usando:
```bash
stop-all-services.bat
start-microservices.bat
```

### Opção Manual: Script Consolidado
Execute o arquivo `recreate-all-tables.sql` diretamente no banco de dados para recriar todas as tabelas de uma vez.

## Observações Importantes

1. **Campos de Auditoria**: Todas as tabelas incluem campos de auditoria herdados de `AuditableEntity`
2. **Sequences**: Cada tabela principal possui sua própria sequence
3. **Relacionamentos**: Implementados conforme as anotações JPA das entidades
4. **Dados Consistentes**: Os IDs dos dados de exemplo são consistentes entre os serviços
5. **Drop/Create**: Os scripts fazem DROP das tabelas existentes antes de recriar

## Estrutura de Relacionamentos

```
TB_ALUNO (1) ←→ (N) TB_TURMA_ALUNO (N) ←→ (1) TB_TURMA
TB_PROFESSOR (1) ←→ (N) TB_TURMA
TB_ESCOLA (1) ←→ (N) TB_ESCOLA_TURMA (N) ←→ (N) TB_ESCOLA_TURMA_ALUNO
```

## Próximos Passos

1. Testar os scripts em ambiente de desenvolvimento
2. Verificar se os microserviços inicializam corretamente
3. Validar os endpoints com os novos dados
4. Ajustar queries se necessário