package dummy_api;

import io.restassured.RestAssured;

public class GetEmployeeById {
	public static void main(String[] args) {
		RestAssured.given()
		.when().get("https://dummy.restapiexample.com/api/v1/employee/1")
		.then().statusCode(200).log().all();
	}
}

