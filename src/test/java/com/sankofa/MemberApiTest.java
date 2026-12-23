package com.sankofa;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.instanceOf;

import java.util.List;

import org.junit.jupiter.api.Test;

import io.restassured.http.ContentType;

public class MemberApiTest {

  @Test
  
  void getMembertoReturn200() {
    given()
    .baseUri("http://localhost:8080")
    .when()
      .get("/api/members")
    .then()
      .statusCode(200)
      .contentType(ContentType.JSON)
      .body("$", instanceOf(List.class));
  }
}
