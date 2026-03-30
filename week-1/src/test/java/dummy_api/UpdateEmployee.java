package dummy_api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class UpdateEmployee {
	public static void main(String[] args) {
		RestAssured.given().contentType(ContentType.JSON)
		.body("{\"name\":\"test_pj_changed\",\"salary\":\"12345\",\"age\":\"22\"}")
		.when().put("https://dummy.restapiexample.com/api/v1/update/1")
		.then().statusCode(200).log().all();
	}
}
