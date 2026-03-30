package get_request_order;

import io.restassured.RestAssured;

public class GetOrderInventory {
	public static void main(String[] args) {
		RestAssured.given()
		.when().get("https://petstore.swagger.io/v2/store/inventory")
		.then().statusCode(200).log().all();
		
	}
}
