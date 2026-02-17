package RestAssureConcepts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GlobalDeclaration {
	final String base_URI= "https://restful-booker.herokuapp.com/";
	final String base_PATH= "/Booking";
	
	@BeforeClass
	public void setup() {
		RestAssured.baseURI= base_URI;
		RestAssured.basePath= base_PATH;
		
	}
	@Test
	public void Request1(){
		RequestSpecification request = RestAssured.given();
		Response response = request.get();
		System.out.println(response.asString());
		
	}
	@Test
	public void Request2(){
		RequestSpecification request = RestAssured.given();
		Response response = request.get();
		System.out.println(response.asString());
	}
}
