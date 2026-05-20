package com.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ApiTest {

    @BeforeClass
    public void setup() {
        String apiKey = System.getenv("REQRES_API_KEY");
        RestAssured.baseURI = "https://reqres.in";
        RestAssured.requestSpecification = given()
            .header("x-api-key", "free_user_3Dy6GECQ2xcdogWmwmNWz3rpKVf");
    }

    // ===== GET =====

    @Test
    public void testGetListUsers() {
        given()
            .when()
            .get("/api/users?page=2")
            .then()
            .statusCode(200)
            .body("page", equalTo(2))
            .body("data", not(empty()));
        System.out.println("✅ Get list users berhasil!");
    }

    @Test
    public void testGetSingleUser() {
        given()
            .when()
            .get("/api/users/2")
            .then()
            .statusCode(200)
            .body("data.id", equalTo(2))
            .body("data.email", notNullValue());
        System.out.println("✅ Get single user berhasil!");
    }

    @Test
    public void testGetUserNotFound() {
        given()
            .when()
            .get("/api/users/99")
            .then()
            .statusCode(404);
        System.out.println("✅ Get user not found berhasil!");
    }

    // ===== POST =====

    @Test
    public void testLogin() {
        String body = """
            {
                "email": "eve.holt@reqres.in",
                "password": "cityslicka"
            }
            """;

        given()
            .contentType("application/json")
            .body(body)
            .when()
            .post("/api/login")
            .then()
            .statusCode(200)
            .body("token", notNullValue());
        System.out.println("✅ Login berhasil!");
    }

    @Test
    public void testLoginGagal() {
        String body = """
            {
                "email": "peter@klaven.com"
            }
            """;

        given()
            .contentType("application/json")
            .body(body)
            .when()
            .post("/api/login")
            .then()
            .statusCode(400)
            .body("error", equalTo("Missing password"));
        System.out.println("✅ Login gagal berhasil divalidasi!");
    }

    @Test
    public void testRegister() {
        String body = """
            {
                "email": "eve.holt@reqres.in",
                "password": "pistol"
            }
            """;

        given()
            .contentType("application/json")
            .body(body)
            .when()
            .post("/api/register")
            .then()
            .statusCode(200)
            .body("id", notNullValue())
            .body("token", notNullValue());
        System.out.println("✅ Register berhasil!");
    }

    // ===== PUT =====

    @Test
    public void testUpdateUser() {
        String body = """
            {
                "name": "Andhika",
                "job": "QA Engineer"
            }
            """;

        given()
            .contentType("application/json")
            .body(body)
            .when()
            .put("/api/users/2")
            .then()
            .statusCode(200)
            .body("name", equalTo("Andhika"))
            .body("job", equalTo("QA Engineer"));
        System.out.println("✅ Update user berhasil!");
    }

    // ===== DELETE =====

    @Test
    public void testDeleteUser() {
        given()
            .when()
            .delete("/api/users/2")
            .then()
            .statusCode(204);
        System.out.println("✅ Delete user berhasil!");
    }
}