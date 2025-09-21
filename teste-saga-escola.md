# Teste do Endpoint Saga - Criar Escola Completa

## 🎯 Endpoint
```
POST http://localhost:8080/escola-completa
```

## 📋 Exemplo de Requisição

### JSON para Testar:
```json
{
  "nomeEscola": "Escola Municipal João da Silva",
  "alunos": [
    {
      "nome": "Ana Carolina Santos",
      "matricula": "2024001",
      "dataNascimento": "2010-05-15",
      "email": "ana.santos@email.com",
      "telefone": "(51) 99999-1111"
    },
    {
      "nome": "Bruno Oliveira Costa",
      "matricula": "2024002", 
      "dataNascimento": "2010-08-22",
      "email": "bruno.costa@email.com",
      "telefone": "(51) 99999-2222"
    },
    {
      "nome": "Carla Ferreira Lima",
      "matricula": "2024003",
      "dataNascimento": "2010-03-10",
      "email": "carla.lima@email.com", 
      "telefone": "(51) 99999-3333"
    }
  ],
  "professor": {
    "nome": "Prof. Roberto Silva Mendes",
    "matricula": "PROF2024001",
    "email": "roberto.mendes@escola.edu.br",
    "especialidade": "Matemática e Física"
  },
  "turma": {
    "codigo": "5A-2024",
    "nome": "5º Ano A - Turma da Manhã"
  }
}
```

## ✅ Resposta de Sucesso Esperada:
```json
{
  "mensagem": "Escola 'Escola Municipal João da Silva' criada com sucesso! Professor: 1, Alunos: [2,3,4], Turma: 5",
  "nomeEscola": "Escola Municipal João da Silva",
  "alunosIds": [2, 3, 4],
  "professorId": 1,
  "turmaId": 5
}
```

## 🔄 Fluxo da Saga:

### Passo 1: Criar Professor
```
POST /professores
{
  "nome": "Prof. Roberto Silva Mendes",
  "matricula": "PROF2024001",
  "email": "roberto.mendes@escola.edu.br",
  "especialidade": "Matemática e Física"
}
→ Retorna ID: 1
```

### Passo 2: Criar Alunos (3x)
```
POST /alunos (Ana Carolina)
POST /alunos (Bruno Oliveira) 
POST /alunos (Carla Ferreira)
→ Retorna IDs: [2, 3, 4]
```

### Passo 3: Criar Turma
```
POST /turmas
{
  "codigo": "5A-2024",
  "nome": "5º Ano A - Turma da Manhã"
}
→ Retorna ID: 5
```

## ❌ Cenário de Rollback:

Se qualquer passo falhar, a Saga executa rollback:

### Exemplo: Falha no Passo 3 (Turma)
1. ✅ Professor criado (ID: 1)
2. ✅ Alunos criados (IDs: [2, 3, 4])  
3. ❌ **FALHA** ao criar Turma

### Rollback Automático:
```
DELETE /alunos/4  ← Remove Carla
DELETE /alunos/3  ← Remove Bruno  
DELETE /alunos/2  ← Remove Ana
DELETE /professores/1  ← Remove Professor
```

### Resposta de Erro:
```json
{
  "error": "Falha na criação da escola: [erro detalhado]. Rollback executado: Aluno 4 removido; Aluno 3 removido; Aluno 2 removido; Professor 1 removido;"
}
```

## 🧪 Como Testar:

### 1. Via Swagger UI:
```
http://localhost:8080/q/swagger-ui
→ Escola Saga
→ POST /escola-completa
→ Cole o JSON acima
→ Execute
```

### 2. Via cURL:
```bash
curl -X POST http://localhost:8080/escola-completa \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer [seu-jwt-token]" \
  -d @exemplo-escola-completa.json
```

### 3. Via Postman:
```
POST http://localhost:8080/escola-completa
Headers:
  Content-Type: application/json
  Authorization: Bearer [seu-jwt-token]
Body: [JSON acima]
```

## 📊 Logs Esperados:

```
INFO  Iniciando Saga: Criar Escola Completa - Escola Municipal João da Silva
INFO  Passo 1: Criando professor
INFO  Professor criado com ID: 1
INFO  Passo 2: Criando 3 alunos
INFO  Aluno criado com ID: 2
INFO  Aluno criado com ID: 3
INFO  Aluno criado com ID: 4
INFO  Passo 3: Criando turma
INFO  Turma criada com ID: 5
INFO  Saga concluída com sucesso: Escola 'Escola Municipal João da Silva' criada com sucesso! Professor: 1, Alunos: [2, 3, 4], Turma: 5
```

## 🔐 Permissões Necessárias:

O usuário precisa ter a role:
```
APM:ESCOLA:NOVO
```

## 💡 Dicas para Teste:

1. **Certifique-se** que todos os microsserviços estão rodando
2. **Use dados únicos** (matrículas diferentes) para evitar conflitos
3. **Monitore os logs** para acompanhar o fluxo da Saga
4. **Teste cenários de falha** alterando dados inválidos
5. **Verifique o rollback** forçando erros nos passos finais