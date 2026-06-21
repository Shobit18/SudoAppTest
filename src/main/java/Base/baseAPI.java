package Base;

import io.restassured.RestAssured;

public class baseAPI {

    public void setup() {

        RestAssured.baseURI =
        "https://reqres.in";
    }
}