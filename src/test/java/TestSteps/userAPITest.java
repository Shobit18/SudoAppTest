package TestSteps;

import static io.restassured.RestAssured.*;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.baseAPI;

public class userAPITest extends baseAPI {

@Test

public void validateUsers(){

setup();

int page =

given()

.when()

.get("/api/users?page=2")

.then()

.statusCode(200)

.extract()

.path("page");

Assert.assertEquals(
page,
2
);
}

@Test

public void validateUserCount(){

setup();

int count =

given()

.when()

.get("/api/users?page=2")

.then()

.extract()

.path("data.size()");

Assert.assertTrue(
count > 0
);
}
}