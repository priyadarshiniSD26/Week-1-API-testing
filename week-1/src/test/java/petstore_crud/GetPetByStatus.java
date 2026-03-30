package petstore_crud;

import io.restassured.RestAssured;

public class GetPetByStatus {
public static void main(String[] args) {
    //findstatus
    
RestAssured.given()
    .when()
        .get("https://petstore.swagger.io/v2/pet/findByStatus?status=sold")
 
    .then()
        .statusCode(200)
           .log().all();
}
}
