package petstore_crud;

import io.restassured.RestAssured;

public class DeletePet {
public static void main(String[] args) {
	//pre-condition
	RestAssured.given()
	
	//http method
	.when().delete("https://petstore.swagger.io/v2/pet/9223372036854775807")
	
	//response
	.then().log().all();
}
}
