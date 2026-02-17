package RestAssureConcepts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;


public class GetMethod {
	@BeforeClass
	public void setup() {
		RestAssured.baseURI= "https://restful-booker.herokuapp.com/";
		//SETTING BASEPATH once
		RestAssured.basePath="/booking";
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
