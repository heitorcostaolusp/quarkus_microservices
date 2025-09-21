<img src="https://upload.wikimedia.org/wikipedia/commons/thumb/8/83/Quarkus-logo.svg/2560px-Quarkus-logo.svg.png" alt="logo" width="500px">

# APM Quarkus

## Tecnologias Utilizadas

É necessário pelo menos java 21 para build de uma aplicação quarkus.

Atualmente a versão utilizada é a 3.20 LTS lançada em Março de 2025.

O Banco de dados utilizado é o Oracle.

## Iniciando a aplicação

Para começar a utilizar a **APM Java Quarkus** acompanhe a seguinte etapa:

No diretório do projeto, você pode inicializar o servidor com o seguinte comando em seu terminal:

```
./mvnw compile quarkus:dev
```

Após a execução do comando, o servidor deve estar executando na rota http://localhost:8080 em modo de desenvolvimento, permitindo *live coding* do projeto.

## Página do desenvolvedor

A tecnologia Quarkus inclui automaticamente uma **página do desenvolvedor** que fornece algumas informações relevantes sobre a aplicação, facilitando a visualização e interação com os recursos disponíveis durante o desenvolvimento.

Com o servidor inicializado, a rota http://localhost:8080/q/dev ficará disponível, onde estará algumas funcionalidades, incluindo:

1. **Métricas**: Informações sobre o uso de CPU, memória e outras métricas.

2. **Extensões**: Lista das extensões Quarkus ativas na aplicação, mostrando quais recursos estão sendo utilizados.

3. **Configurações**: Detalhes sobre as configurações da aplicação, incluindo propriedades específicas do Quarkus e outras configurações personalizadas.

4. **Hibernate ORM**: Detalhes sobre as entidades e suas relações.

5. **Swagger UI**: O Quarkus integra automaticamente o Swagger UI para facilitar a visualização e teste dos endpoints da API. É possível acessar a documentação no endereço http://localhost:8080/q/swagger-ui/.

## Configuração do Banco de Dados

Para configurar o banco de dados, edite o arquivo `application.properties` localizado em `src/main/resources/` com as informações de conexão do seu banco de dados. Exemplo:

```
quarkus.datasource.db-kind=oracle
quarkus.datasource.username=seu-usuario
quarkus.datasource.password=sua-senha
quarkus.datasource.jdbc:oracle:thin:@apm.oracle-des.procergs.reders:1525/pr01
quarkus.hibernate-orm.database.generation=update
```

## Testes

Para executar os testes, utilize o seguinte comando:

```
./mvnw test
```

## Deploy no OpenShift

A APM Java Quarkus é implantada no **OpenShift**. Para maiores instruções acessar o link "https://desenvolvimento.blog.intra.rs.gov.br/".

## Guias relevantes

Abaixo, uma lista com alguns guias úteis para o desenvolvimento na tecnologia Quarkus.

- [Hibernate ORM](https://quarkus.io/guides/hibernate-orm): Define your persistent model with Hibernate ORM and JPA.
- [SmallRye OpenAPI](https://quarkus.io/guides/openapi-swaggerui): Document your REST APIs with OpenAPI - comes with Swagger UI. 
- [Guias - Quarkus](https://pt.quarkus.io/guides/): Tutorias curtos para a implementação de pontos específicos.
- [Wiki do Quarkus](https://github.com/quarkusio/quarkus/wiki): Página github de wiki do quarkus
- [Releasing LTS](https://github.com/quarkusio/quarkus/wiki/Releasing-LTS): Página com release LTS do quarkus