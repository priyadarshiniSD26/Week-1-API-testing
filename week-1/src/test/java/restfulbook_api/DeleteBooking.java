package restfulbook_api;

import io.restassured.RestAssured;

public class DeleteBooking {
public static void main(String[] args) {

RestAssured.given()
.header("Content-Type","application/json")
.header("Cookie","token=3ef57a4d0bb43b8")
.when()
.delete("https://restful-booker.herokuapp.com/booking/1")
.then()
.statusCode(201)
.log().all();
}
}
