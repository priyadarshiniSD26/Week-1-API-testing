package petstore_crud;

import io.restassured.RestAssured;

public class GetAllPet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   
		//pre-conditions
         RestAssured.given()
         
         //http method
         .when()
             .get("https://petstore.swagger.io/v2/pet/9223372036854775807")
      
         
         //response
         .then()
             .statusCode(200)
                .log().all();
         
         

         
         
	}

}
