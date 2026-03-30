package get_request_user;

import io.restassured.RestAssured;

public class GetLogin {
	public static void main(String[] args) {
		RestAssured.given()
		.when().get("https://petstore.swagger.io/v2/user/login")
		.then().statusCode(200).log().all();
	}
}
