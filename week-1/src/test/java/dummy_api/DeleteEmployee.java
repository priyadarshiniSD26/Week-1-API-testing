package dummy_api;

import io.restassured.RestAssured;

public class DeleteEmployee {
	public static void main(String[] args) {
		RestAssured.given()
		.when().delete("https://dummy.restapiexample.com/api/v1/delete/1")
		.then().statusCode(200).log().all();
	}
}
