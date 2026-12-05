package test.petStoreTest;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import test.data.GeneratePet;
import test.data.GenerateUpdatedPet;
import test.helper.PetHelper;
import test.module.PetStatuses;
import test.module.request.RequestCreatedPet;
import test.module.response.ResponseUploadImage;
import test.module.update.UpdatedPet;
import test.spec.ResponseSpec;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PetTests {

    @BeforeEach
    public void setUp(){
        baseURI = "https://petstore.swagger.io/v2";
    }

    @Test
    @DisplayName("Поиск питомца по id")
    public void findPetById(){
        RequestCreatedPet pet = GeneratePet.generateNewPet();
        PetHelper.sendPostRequest(pet);
        PetHelper.sendGetRequest(pet);
    }

    @Test
    @DisplayName("Обновление имени и статуса питомца")
    public void updateNameAndStatusOfPet(){
        RequestCreatedPet pet = GeneratePet.generateNewPet();
        pet.setStatus(PetStatuses.AVAILABLE);
        PetHelper.sendPostRequest(pet);
        PetHelper.sendPostRequest(pet);
        String newName = "Achill";
        String newStatus = "sold";

        given().pathParam("petId", pet.getId()).formParam("name", newName).formParam("status",newStatus)
                .when().post("/pet/{petId}")
                .then().spec(ResponseSpec.spec(200));

        given().pathParam("petId", pet.getId())
                .when().get("/pet/{petId}")
                .then().spec(ResponseSpec.spec(200))
                .body("name", equalTo(newName))
                .body("status", equalTo(newStatus));
    }

    @Test
    @DisplayName("Удаление питомца по id")
    public void deletePetById(){
        RequestCreatedPet pet = GeneratePet.generateNewPet();
        PetHelper.sendPostRequest(pet);
        PetHelper.sendGetRequest(pet);

        given().pathParam("petId", pet.getId())
                .when().delete("/pet/{petId}")
                .then().spec(ResponseSpec.spec(200));

        given().pathParam("petId", pet.getId())
                .when().get("/pet/{petId}")
                .then().spec(ResponseSpec.spec(404));
    }

    @ParameterizedTest
    @DisplayName("Загрузка изображения")
    @MethodSource("test.data.UploadImageGenerator#generateImage")
    public void uploadsAnImage(ResponseUploadImage uploadImage){
        RequestCreatedPet pet = GeneratePet.generateNewPet();
        PetHelper.sendPostRequest(pet);
        PetHelper.sendGetRequest(pet);

        given().pathParam("petId", pet.getId()).multiPart("additionalMetadata",uploadImage.getAdditionalMetadata()).multiPart("file",uploadImage.getFile())
                .when().post("/pet/{petId}/uploadImage")
                .then().spec(ResponseSpec.spec(200));
    }

    @Test
    @DisplayName("Добавление нового питомц в магазин")
    public void createNewPet(){
        RequestCreatedPet pet = GeneratePet.generateNewPet();
        PetHelper.sendPostRequest(pet);
        PetHelper.sendGetRequest(pet);
    }

    @Test
    @DisplayName("Обновление данных питомца")
    public void updatePet(){
        RequestCreatedPet pet = GeneratePet.generateNewPet();
        PetHelper.sendPostRequest(pet);
        PetHelper.sendGetRequest(pet);

        UpdatedPet updatedPet = GenerateUpdatedPet.generateUpdatedPet(pet);

        given().contentType(ContentType.JSON).body(updatedPet)
                .when().put("/pet")
                .then().spec(ResponseSpec.spec(200));
    }

    @Test
    @DisplayName("Поиск питомца по статусу")
    public void findPetByStatus(){
        RequestCreatedPet pet1 = GeneratePet.generateNewPet();
        pet1.setStatus(PetStatuses.PENDING);
        PetHelper.sendPostRequest(pet1);
        PetHelper.sendGetRequest(pet1);
        RequestCreatedPet pet2 = GeneratePet.generateNewPet();
        pet2.setStatus(PetStatuses.PENDING);
        PetHelper.sendPostRequest(pet2);
        PetHelper.sendGetRequest(pet2);

        String searchingStatus = "sold";

        given().queryParam("status", searchingStatus)
                .when().get("/pet/findByStatus")
                .then().spec(ResponseSpec.spec(200));
    }
}