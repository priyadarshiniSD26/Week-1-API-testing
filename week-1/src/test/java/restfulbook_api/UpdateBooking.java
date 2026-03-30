package restfulbook_api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class UpdateBooking {
public static void main(String[] args) {

RestAssured.given()
.contentType(ContentType.JSON)
.header("Accept","application/json")
.header("Cookie","token=3ef57a4d0bb43b8")
.body("{\n" +
        "    \"firstname\" : \"lily\",\n" +
        "    \"lastname\" : \"Brown\",\n" +
        "    \"totalprice\" : 333,\n" +
        "    \"depositpaid\" : true,\n" +
        "    \"bookingdates\" : {\n" +
        "        \"checkin\" : \"2018-01-01\",\n" +
        "        \"checkout\" : \"2019-01-01\"\n" +
        "    },\n" +
        "    \"additionalneeds\" : \"lunch and dinner\"\n" +
        "}")
.when()
.put("https://restful-booker.herokuapp.com/booking/1230")
.then()
.log().all();
}
}
