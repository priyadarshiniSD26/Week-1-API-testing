package get_request_user;

import io.restassured.RestAssured;

public class GetUserByName {
	public static void main(String[] args) {
		RestAssured.given()
		.when().get("https://petstore.swagger.io/v2/user/user1")
		.then().statusCode(200).log().all();
		
	}
}
