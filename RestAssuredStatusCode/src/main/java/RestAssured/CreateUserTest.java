import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.annotations.Test;

public class CreateUserTest {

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
.given().header("Content-Type", "application/json")
.body(requestBody.toString())
.when().post();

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
}