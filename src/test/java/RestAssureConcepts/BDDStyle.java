
//Write Rest-Assure program BDDSTYLE to verify status code
package RestAssureConcepts;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class BDDStyle {
	@Test
	public void GetBookingIds_VerifyStatusCode() {
		//Given
		RestAssured.given().baseUri("https://restful-booker.herokuapp.com/")
		//When
		.when()
			.get("/booking")
		//Then
		.then()
			.statusCode(200)
			.statusLine("HTTP/1.1 200 OK");
		
}
}