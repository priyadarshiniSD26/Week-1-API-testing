package nizahrm_crud;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class UpdateProjectId {
public static void main(String[] args) {
	RestAssured.given().contentType(ContentType.JSON).body("{\r\n"
			+ "  \"createdBy\": \"lily\",\r\n"
			+ "  \"projectName\": \"project_pd\",\r\n"
			+ "  \"status\": \"Completed\",\r\n"
			+ "  \"teamSize\": 0\r\n"
			+ "}")
	.when().put("http://49.249.28.218:8091/project/NH_PROJ_2935")
	.then().statusCode(200).log().all();
}
}
