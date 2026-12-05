package test.helper;

import io.restassured.http.ContentType;
import test.module.request.RequestCreatedUser;
import test.module.update.UpdatedUser;
import test.spec.ResponseSpec;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class UserHelper {

    public static void sendPostRequest(RequestCreatedUser user) {
        given().contentType(ContentType.JSON).body(user)
                .when().post("/user")
                .then().spec(ResponseSpec.spec(200));
    }

    public static void sendGetRequest(RequestCreatedUser user) {
        given().pathParam("username", user.getUsername())
                .when().get("/user/{username}")
                .then().spec(ResponseSpec.spec(200))
                .body("id", equalTo(user.getId().intValue()))
                .body("username", equalTo(user.getUsername()))
                .body("firstName", equalTo(user.getFirstName()))
                .body("lastName", equalTo(user.getLastName()))
                .body("email", equalTo(user.getEmail()))
                .body("password", equalTo(user.getPassword()))
                .body("phone", equalTo(user.getPhone()))
                .body("userStatus", equalTo(user.getUserStatus()));
    }

    public static void sendGetRequestUpdatedUser(UpdatedUser user) {
        given().pathParam("username", user.getUsername())
                .when().get("/user/{username}")
                .then().spec(ResponseSpec.spec(200))
                .body("id", equalTo(user.getId().intValue()))
                .body("username", equalTo(user.getUsername()))
                .body("firstName", equalTo(user.getFirstName()))
                .body("lastName", equalTo(user.getLastName()))
                .body("email", equalTo(user.getEmail()))
                .body("password", equalTo(user.getPassword()))
                .body("phone", equalTo(user.getPhone()))
                .body("userStatus", equalTo(user.getUserStatus()));
    }
}