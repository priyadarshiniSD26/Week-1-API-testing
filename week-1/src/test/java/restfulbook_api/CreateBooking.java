package restfulbook_api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateBooking {
public static void main(String[] args) {
	RestAssured.given().contentType(ContentType.JSON)
	.body("{\r\n"
			+ "    \"firstname\" : \"lily\",\r\n"
			+ "    \"lastname\" : \"Brown\",\r\n"
			+ "    \"totalprice\" : 111,\r\n"
			+ "    \"depositpaid\" : true,\r\n"
			+ "    \"bookingdates\" : {\r\n"
			+ "        \"checkin\" : \"2018-01-01\",\r\n"
			+ "        \"checkout\" : \"2019-01-01\"\r\n"
			+ "    },\r\n"
			+ "    \"additionalneeds\" : \"lunch\"\r\n"
			+ "}")
	.when().post("https://restful-booker.herokuapp.com/booking")
	.then().statusCode(200).log().all();
}
}
