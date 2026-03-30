package restfulbook_api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateToken {
public static void main(String[] args) {
	RestAssured.given().contentType(ContentType.JSON).body("{\r\n"
			+ "    \"username\" : \"admin\",\r\n"
			+ "    \"password\" : \"password123\"\r\n"
			+ "}")
	.when().post("https://restful-booker.herokuapp.com/auth")
	.then().statusCode(200).log().all();
}
}
