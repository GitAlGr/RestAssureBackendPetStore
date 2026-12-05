package test.helper;

import io.restassured.http.ContentType;
import test.module.request.RequestCreatedOrder;
import test.spec.ResponseSpec;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class OrderHelper {

    public static void sendPostRequest(RequestCreatedOrder order) {
        given().contentType(ContentType.JSON).body(order)
                .when().post("/store/order")
                .then().spec(ResponseSpec.spec(200));
    }

    public static void sendGetRequest(RequestCreatedOrder order) {
        given().pathParam("orderId", order.getId())
                .when().get("/store/order/{orderId}")
                .then().spec(ResponseSpec.spec(200))
                .body("petId", equalTo(order.getPetId().intValue()))
                .body("quantity", equalTo(order.getQuantity()))
                .body("shipDate", notNullValue())
                .body("status", equalToIgnoringCase(order.getStatus().getValue()))
                .body("complete", equalTo(order.isComplete()));
    }
}