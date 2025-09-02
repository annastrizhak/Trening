package org.example;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@DisplayName("Автотесты для Postman Echo API с RestAssured")
public class PostmanEchoTests extends BaseTest {

    @Test
    @DisplayName("GET Request: Проверка параметров запроса и кода ответа")
    void testGetRequest() {
        Map<String, String> expectedArgs = new HashMap<>();
        expectedArgs.put("foo", "bar");
        expectedArgs.put("param1", "value1");

        given()
                .param("foo", "bar")
                .param("param1", "value1")
                .when()
                .get("/get")
                .then()
                .statusCode(200)
                .body("args", equalTo(expectedArgs))
                .body("url", containsString("https://postman-echo.com/get?foo=bar&param1=value1"));
    }

    @Test
    @DisplayName("POST Request (Raw JSON): Проверка тела запроса и кода ответа")
    void testPostRequestJson() {
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("name", "Anna Strizak");
        requestBody.put("age", 30);
        requestBody.put("isStudent", true);
        requestBody.put("courses", new String[]{"QA Automation", "Java"});

        given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("json.name", equalTo("Anna Strizak"))
                .body("json.age", equalTo(30))
                .body("json.isStudent", equalTo(true))
                .body("json.courses", containsInAnyOrder("QA Automation", "Java"));
    }

    @Test
    @DisplayName("POST Request (Raw Text): Проверка тела запроса и кода ответа")
    void testPostRequestRawText() {
        String requestText = "Привет, Postman Echo! Это просто текстовое сообщение.";

        given()
                .contentType(ContentType.TEXT)
                .body(requestText)
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("data", equalTo(requestText))
                .header("Content-Type", containsString("application/json"));
    }

    @Test
    @DisplayName("POST Request (Form Data / x-www-form-urlencoded): Проверка тела запроса и кода ответа")
    void testPostRequestFormData() {
        Map<String, String> expectedFormData = new HashMap<>();
        expectedFormData.put("username", "anna_strizak");
        expectedFormData.put("email", "anna.s@example.com");
        expectedFormData.put("age", "30");
        expectedFormData.put("isAdmin", "true");

        given()
                .contentType(ContentType.URLENC)
                .formParam("username", "anna_strizak")
                .formParam("email", "anna.s@example.com")
                .formParam("age", 30)
                .formParam("isAdmin", true)
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("form", equalTo(expectedFormData));
    }

    @Test
    @DisplayName("PUT Request: Проверка тела запроса и кода ответа")
    void testPutRequest() {
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("id", "123");
        requestBody.put("status", "updated");
        requestBody.put("message", "Resource has been replaced");

        given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .put("/put")
                .then()
                .statusCode(200)
                .body("json.id", equalTo("123"))
                .body("json.status", equalTo("updated"));
    }

    @Test
    @DisplayName("PATCH Request: Проверка тела запроса и кода ответа")
    void testPatchRequest() {
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("status", "partially_updated");
        requestBody.put("version", 2);

        given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .patch("/patch")
                .then()
                .statusCode(200)
                .body("json.status", equalTo("partially_updated"))
                .body("json.version", equalTo(2));
    }

    @Test
    @DisplayName("DELETE Request: Проверка метода и кода ответа")
    void testDeleteRequest() {
        given()
                .when()
                .delete("/delete")
                .then()
                .statusCode(200)
                .body("method", equalTo("DELETE"))
                .body("json", nullValue());
    }
}

