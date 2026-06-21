package TestSteps;

import static io.restassured.RestAssured.*;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.baseAPI;

public class loginAPITest extends baseAPI {

@Test

public void validLoginTest(){

setup();

String response =

given()

.header(
"Content-Type",
"application/json"
)

.body(

"{\"email\":\"eve.holt@reqres.in\","
+
"\"password\":\"cityslicka\"}"

)

.when()

.post("/api/login")

.then()

.statusCode(200)

.extract()

.path("token");

Assert.assertNotNull(response);

System.out.println(response);
}

@Test

public void missingPassword(){

setup();

given()

.header(
"Content-Type",
"application/json"
)

.body(

"{\"email\":\"peter@klaven\"}"

)

.when()

.post("/api/login")

.then()

.statusCode(400)

.log().all();
}
}