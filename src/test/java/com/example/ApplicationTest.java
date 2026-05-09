package com.example;

import org.junit.jupiter.api.Test;
import static  io.restassured.RestAssured.*;

public class ApplicationTest {

    @Test
    void testApplicationRunning(){

        given().when().get("http://localhost:8081").then().statusCode(200);
    }
}
