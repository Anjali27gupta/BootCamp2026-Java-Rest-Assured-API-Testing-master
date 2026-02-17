package RestAssureConcepts;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

public class NonBDDStyle {

    @Test

    public void GetBookingIds_VerifyStatusCode() {

        // Create request specification
        RequestSpecification request = RestAssured.given();

        // Adding base URI
        request.baseUri("https://restful-booker.herokuapp.com/booking");

        // Hitting GET request
        Response response = request.get();

        // Print response body
        String resString = response.asString();
        System.out.println("Response Details : " + resString);

        // Validation
        ValidatableResponse valRes = response.then();
        valRes.statusCode(200);

        valRes.statusLine("HTTP/1.1 200 OK");

    }

}
 