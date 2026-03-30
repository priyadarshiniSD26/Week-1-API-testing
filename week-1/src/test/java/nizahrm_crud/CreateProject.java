package nizahrm_crud;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateProject {
public static void main(String[] args) {
	//pre-condition
	RestAssured.given().contentType(ContentType.JSON)
	.body("{\r\n"
			+ "  \"createdBy\": \"lily\",\r\n"
			+ "  \"projectName\": \"project_pd\",\r\n"
			+ "  \"status\": \"OnGoing\",\r\n"
			+ "  \"teamSize\": 0\r\n"
			+ "}")
	
	//http method
	.when().post("http://49.249.28.218:8091/addProject")

	//response
	.then().statusCode(201).log().all();
}
}
