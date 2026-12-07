package test.petStoreTest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import test.data.GenerateOrder;
import test.helper.OrderHelper;
import test.module.request.RequestCreatedOrder;
import test.spec.ResponseSpec;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

public class OrderTests {

    @BeforeEach
    public void setUp() {
        baseURI = "https://petstore.swagger.io/v2";
    }
//сысы
    @Test
    @DisplayName("Инвентаризация магазина")
    public void returnPetInventory() {
        given()
                .when().get("/store/inventory")
                .then().spec(ResponseSpec.spec(200));
    }

    @Test
    @DisplayName("Поиск заказа по id")
    public void findOrderById() {
        RequestCreatedOrder order = GenerateOrder.generateNewOrder();
        OrderHelper.sendPostRequest(order);
        OrderHelper.sendGetRequest(order);
    }

    @Test
    @DisplayName("Удаление заказа по id")
    public void deleteOrderById() {
        RequestCreatedOrder order = GenerateOrder.generateNewOrder();
        OrderHelper.sendPostRequest(order);
        OrderHelper.sendGetRequest(order);

        given().pathParam("orderId", order.getId())
                .when().delete("/store/order/{orderId}")
                .then().spec(ResponseSpec.spec(200));

        given().pathParam("orderId", order.getId())
                .when().get("/store/order/{orderId}")
                .then().spec(ResponseSpec.spec(404));
    }

    @Test
    @DisplayName("Создание нового заказа")
    public void createNewOrder() {
        RequestCreatedOrder order = GenerateOrder.generateNewOrder();
        OrderHelper.sendPostRequest(order);
        OrderHelper.sendGetRequest(order);
    }
}