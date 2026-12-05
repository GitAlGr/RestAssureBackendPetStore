package test.petStoreTest;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import test.data.GenerateUpdatedUser;
import test.data.GenerateUser;
import test.helper.UserHelper;
import test.module.request.RequestCreatedUser;
import test.module.update.UpdatedUser;
import test.spec.ResponseSpec;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

public class UserTests {

    @BeforeEach
    public void setUp() {
        baseURI = "https://petstore.swagger.io/v2";
    }

    @Test
    @DisplayName("Добавление массива пользователей")
    public void addArrayOfUsers() {
        RequestCreatedUser user1 = GenerateUser.generateNewUser();
        UserHelper.sendPostRequest(user1);
        UserHelper.sendGetRequest(user1);
        RequestCreatedUser user2 = GenerateUser.generateNewUser();
        UserHelper.sendPostRequest(user2);
        UserHelper.sendGetRequest(user2);
        ArrayList<RequestCreatedUser> users = new ArrayList<>();
        users.add(user1);
        users.add(user2);

        given().contentType(ContentType.JSON).body(users)
                .when().post("/user/createWithArray")
                .then().spec(ResponseSpec.spec(200));
    }

    @Test
    @DisplayName("Добавление списка пользователей")
    public void addListOfUsers() {
        RequestCreatedUser user1 = GenerateUser.generateNewUser();
        RequestCreatedUser user2 = GenerateUser.generateNewUser();
        List<RequestCreatedUser> users = List.of(user1, user2);

        given().contentType(ContentType.JSON).body(users)
                .when().post("/user/createWithList")
                .then().spec(ResponseSpec.spec(200));
    }

    @Test
    @DisplayName("Найти пользователя по username")
    public void findUserByUsername() {
        RequestCreatedUser user = GenerateUser.generateNewUser();
        UserHelper.sendPostRequest(user);
        UserHelper.sendGetRequest(user);
    }

    @Test
    @DisplayName("Обновить информацию о пользователе")
    public void updateUser() {
        RequestCreatedUser user = GenerateUser.generateNewUser();
        UserHelper.sendPostRequest(user);
        UserHelper.sendGetRequest(user);

        UpdatedUser updatedUser = GenerateUpdatedUser.generateUpdatedUser(user);
        given().pathParam("username", user.getUsername()).contentType(ContentType.JSON).body(updatedUser)
                .when().put("/user/{username}")
                .then().spec(ResponseSpec.spec(200));
        UserHelper.sendGetRequestUpdatedUser(updatedUser);
    }

    @Test
    @DisplayName("Удаление пользователя на его username")
    public void deleteUserByHisUsername() {
        RequestCreatedUser user = GenerateUser.generateNewUser();
        UserHelper.sendPostRequest(user);
        UserHelper.sendGetRequest(user);

        given().pathParam("username", user.getUsername())
                .when().delete("/user/{username}")
                .then().spec(ResponseSpec.spec(200));

        given().pathParam("username", user.getUsername())
                .when().get("/user/{username}")
                .then().spec(ResponseSpec.spec(404));
    }

    @Test
    @DisplayName("Проверка возможности залогинится")
    public void login() {
        RequestCreatedUser user = GenerateUser.generateNewUser();
        UserHelper.sendPostRequest(user);
        UserHelper.sendGetRequest(user);

        given().queryParam("username", user.getUsername()).queryParam("password", user.getPassword())
                .when().get("/user/login")
                .then().spec(ResponseSpec.spec(200));
    }

    @Test
    @DisplayName("Разлогиниваемся")
    public void logout() {
        given()
                .when().get("/user/logout")
                .then().spec(ResponseSpec.spec(200));
    }

    @Test
    @DisplayName("Создание нового пользователя")
    public void createUser() {
        RequestCreatedUser user = GenerateUser.generateNewUser();
        UserHelper.sendPostRequest(user);
        UserHelper.sendGetRequest(user);
    }
}