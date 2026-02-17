
import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AuthorizationDemo{

@Test
public void createUserTest() {
RestAssured.baseURI = "https://dummy.restapiexample.com/api/v1/create";

// Create JSON Object (Request Body)
JSONObject requestBody = new JSONObject();
requestBody.put("name", "Raghu");
requestBody.put("salary", "123456");
requestBody.put("age", "47");

// Generate POST Request & Get Response
Response response = RestAssured
.given()
.header("Content-Type", "application/json")
.body(requestBody.toString())
.when()
.post();

// Get Status Code
int statusCode = response.getStatusCode();
System.out.println("Status Code: " + statusCode);

// Print Complete Response
System.out.println("Complete Response:");
System.out.println(response.asString());

// Print Response Body
System.out.println("Response Body:");
System.out.println(response.getBody().asString());

// Print Response Status Line
String statusLine = response.getStatusLine();
System.out.println("Status Line: " + statusLine);

// Print Content Type
String contentType = response.getContentType();
System.out.println("Content Type: " + contentType);

// Display Response Time
long responseTime = response.getTime();
System.out.println("Response Time: " + responseTime + " ms");
    }
public void GetWeatherDataByCity()
{
	//create request specification
	RequestSpecification requestSpec = RestAssured.given();
	requestSpec.baseUri("https://api.openweathermap.org");
	requestSpec.basePath("/geo/1.0/direct?q={city name},&appid={API key}");
	requestSpec.queryParam("city name", "Delhi").queryParam("appid", "a02267ca317a8e08a9e91d93f209ca92");
	Response response = requestSpec.get();
	System.out.println("Responsne status line:" + response.statusLine());
	System.out.println("Response body:" + response.body().asString());	
}
}
