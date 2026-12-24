package com.sankofa;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.instanceOf;

import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class MemberApiTest {
  private Integer createdMemberId;
  @BeforeAll
  static void setup() {
    RestAssured.baseURI = System.getProperty("baseUrl", "http://localhost:8080");
  }

  @Test
  
  void getMembertoReturn200() {
    given()
    .when()
      .get("/api/members")
    .then()
      .statusCode(200)
      .contentType(ContentType.JSON)
      .body("$", instanceOf(List.class));
  }


@Test

void getExistingMemberstoReturnExpectedName() {
    int memberId = 5;
    given()
    .contentType(ContentType.JSON)
    .body("""
        {"id": %d, "name": "WrongName"}  
        """.formatted(memberId))
    .when()
      .post("/api/members")
    .then()
    .statusCode(200);
    createdMemberId = memberId;

    given()
      
      .pathParam("id", memberId)
    .when()
      .get("/api/members/{id}")
    .then()
    .statusCode(200)
    .contentType(ContentType.JSON)
    .body("id", equalTo(memberId))
    .body("name", equalTo("David"));
  }

  @AfterEach

  void cleanup() {
    if (createdMemberId != null) {
      given()
        .pathParam("id", createdMemberId)
      .when()
        .delete("/api/members/{id}")
      .then()
      .statusCode(200);
    }

  }
}
