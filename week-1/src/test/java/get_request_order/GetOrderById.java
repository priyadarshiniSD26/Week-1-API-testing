package get_request_order;

import io.restassured.RestAssured;

public class GetOrderById {
public static void main(String[] args) {
		
		RestAssured.given()
		.when().get("https://petstore.swagger.io/v2/store/order/3")
		.then().statusCode(200).log().all();
	}
}
