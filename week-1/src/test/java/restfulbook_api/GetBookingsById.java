package restfulbook_api;

import io.restassured.RestAssured;

public class GetBookingsById {
public static void main(String[] args) {
	RestAssured.given()
	.when().get("https://restful-booker.herokuapp.com/booking/1230")
	.then().statusCode(200).log().all();
}
}
