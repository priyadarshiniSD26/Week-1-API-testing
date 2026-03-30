package dummy_api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateEmployee {
public static void main(String[] args) {
	RestAssured.given().contentType(ContentType.JSON)
	.body("{\"name\":\"test_pj\",\"salary\":\"12345\",\"age\":\"22\"}")
	.when().post("https://dummy.restapiexample.com/api/v1/create")
	.then().statusCode(200).log().all();
}
}
