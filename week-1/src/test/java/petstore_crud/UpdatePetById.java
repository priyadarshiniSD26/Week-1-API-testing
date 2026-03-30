package petstore_crud;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class UpdatePetById {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        //pre-condition
		RestAssured.given().contentType(ContentType.JSON).body("\r\n"
				+ "{\r\n"
				+ "    \"id\": 9223372036854775807,\r\n"
				+ "    \"category\": {\r\n"
				+ "        \"id\": 0,\r\n"
				+ "        \"name\": \"string\"\r\n"
				+ "    },\r\n"
				+ "    \"name\": \"tony\",\r\n"
				+ "    \"photoUrls\": [\r\n"
				+ "        \"string\"\r\n"
				+ "    ],\r\n"
				+ "    \"tags\": [\r\n"
				+ "        {\r\n"
				+ "            \"id\": 0,\r\n"
				+ "            \"name\": \"string\"\r\n"
				+ "        }\r\n"
				+ "    ],\r\n"
				+ "    \"status\": \"out of stock\"\r\n"
				+ "}")
		
		//http method
		.when().put("https://petstore.swagger.io/v2/pet")
		
		
		//response
		.then().log().all();
	}

}
