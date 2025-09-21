package com.procergs.apm.resource.aluno;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.hasItems;
import com.procergs.apm.domain.aluno.AlunoDto;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.security.TestSecurity;
import io.restassured.RestAssured;
import io.restassured.config.EncoderConfig;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;


@QuarkusTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class AlunoResourceTestIT {

    @Test
    @TestSecurity(user = "usuarioTest", roles = {"APM:ALUNO:CONSULTAR"})
    @Order(1)
    public void testListarAluno() {
        given().when() //
                .get("/alunos?tamanhoPagina=20") //
                .then() //
                .statusCode(200) //
                .body("data.size()", equalTo(10))
                .body("data.nomeAlu", hasItems("João da Silva", "Maria da Costa"));
    }

    @Test
    @TestSecurity(user = "usuarioTest", roles = {"APM:ALUNO:CONSULTAR"})
    @Order(2)
    public void testListarAlunoPaginaInvalida() {
        given().when() //
                .get("/alunos?tamanhoPagina=20&pagina=50") //
                .then() //
                .statusCode(400) //
                .body("message",
                        hasItems("A página deve ser entre 1 e 1"));
    }

    @Test
    @TestSecurity(user = "usuarioTest", roles = {"APM:ALUNO:CONSULTAR"})
    @Order(3)
    public void testListarAlunoPaginaZero() {
        given().when() //
                .get("/alunos?tamanhoPagina=20&pagina=0") //
                .then() //
                .statusCode(400) //
                .body("message",
                        hasItems("A página deve ser entre 1 e 1"));
    }

    @Test
    @TestSecurity(user = "usuarioTest", roles = {"APM:ALUNO:CONSULTAR"})
    @Order(4)
    public void testConsultarAluno() {
        given() //
                .when() //
                .get("/alunos/9910") //
                .then() //
                .statusCode(200) //
                .body("nomeAlu", equalTo("Juliana Lima")); //
    }

    @Test
    @TestSecurity(user = "usuarioTest", roles = {"APM:ALUNO:CONSULTAR"})
    @Order(5)
    public void testConsultarAlunoNaoExistente() {
        given() //
                .when() //
                .get("/alunos/11") //
                .then() //
                .statusCode(404) //
                .body("message",
                        hasItems("Aluno não encontrado"));
    }

    @Test
    @Order(6)
    public void testaContarAluno() {
        given() //
                .when() //
                .get("/alunos/total") //
                .then() //
                .statusCode(200) //
                .body(equalTo("10"));
    }

    @Test
    @TestSecurity(user = "usuarioTest", roles = {"APM:ALUNO:EXCLUIR", "APM:ALUNO:CONSULTAR"})
    @Order(7)
    public void testaExcluirAluno() {
        given() //
                .contentType("application/json") //
                .when().delete("/alunos/996") //
                .then() //
                .statusCode(204);

        given().when() //
                .get("/alunos?tamanhoPagina=20") //
                .then() //
                .body("data.size()", equalTo(9));
    }

    @Test
    @TestSecurity(user = "usuarioTest", roles = {"APM:ALUNO:EDITAR", "APM:ALUNO:CONSULTAR"})
    @Order(8)
    public void testaEditarAluno() {
        AlunoDto dto = AlunoDto.builder() //
                .nomeAlu("Aluno Alterado").build(); //

        given() //
                .body(dto) //
                .contentType("application/json") //
                .when().put("/alunos/991") //
                .then() //
                .log().ifError()//
                .statusCode(204);

        given() //
                .when() //
                .get("/alunos/991") //
                .then() //
                .statusCode(200) //
                .body("nomeAlu", equalTo("Aluno Alterado"));
    }

    @Test
    @TestSecurity(user = "usuarioTest", roles = {"APM:ALUNO:EDITAR", "APM:ALUNO:CONSULTAR"})
    @Order(9)
    public void testaEditarAlunoNaoExistente() {
        AlunoDto dto = AlunoDto.builder() //
                .nomeAlu("Aluno Alterado").build(); //

        given() //
                .body(dto) //
                .contentType("application/json") //
                .when().put("/alunos/111") //
                .then() //
                .statusCode(404) //
                .body("message",
                        hasItems("Nenhum aluno encontrado"));
    }

    @Test
    @TestSecurity(user = "usuarioTest", roles = {"APM:ALUNO:NOVO"})
    @Order(10)
    public void testaIncluirAluno() {
        AlunoDto dto = AlunoDto.builder() //
                .nomeAlu("Aluno Novo").build(); //

        given() //
                .body(dto) //
                .contentType("application/json") //
                .when().post("/alunos") //
                .then() //
                .log().ifError()//
                .statusCode(201);
    }

    @Test
    @TestSecurity(user = "usuarioTest", roles = {"APM:ALUNO:NOVO"})
    @Order(11)
    public void testaIncluirAlunoJaExistente() {
        AlunoDto dto = AlunoDto.builder() //
                .nomeAlu("Igor Souza").build(); //

        given() //
                .body(dto) //
                .contentType("application/json") //
                .when().post("/alunos") //
                .then() //
                .log().ifError()//
                .statusCode(400) //
                .body("message",
                        hasItems("Aluno 'Igor Souza' já existe no banco de dados."));
    }

    @Test
    @TestSecurity(user = "usuarioTest", roles = {"APM:ALUNO:NOVO"})
    @Order(12)
    public void testaEnviarArquivoComAlunos() {

        String csvContent = "nomeAlu\nJohn Doe\nJane Doe\nGustavo Almeida";

        given().config(RestAssured.config() //
                .encoderConfig(EncoderConfig.encoderConfig() //
                        .encodeContentTypeAs("multipart/form-data", ContentType.TEXT))//
        ) //
                .multiPart("file", "alunos.csv", csvContent.getBytes(), "text/csv") //
                .when() //
                .post("/alunos/upload") //
                .then() //
                .statusCode(200) //
                .body(equalTo("2 registros inseridos."));
    }
}
