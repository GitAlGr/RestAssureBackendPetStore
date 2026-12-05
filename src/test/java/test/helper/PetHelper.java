package test.helper;

import io.restassured.http.ContentType;
import test.module.request.RequestCreatedPet;
import test.module.update.UpdatedPet;
import test.spec.ResponseSpec;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.equalToIgnoringCase;

public class PetHelper {

    public static void sendPostRequest(RequestCreatedPet pet) {
        given().contentType(ContentType.JSON).body(pet)
                .when().post("/pet")
                .then().spec(ResponseSpec.spec(200));
    }

    public static void sendGetRequest(RequestCreatedPet pet) {
        given().pathParam("petId", pet.getId())
                .when().get("/pet/{petId}")
                .then().spec(ResponseSpec.spec(200))
                .body("category.id", equalTo(pet.getCategory().getId().intValue()))
                .body("category.name", equalTo(pet.getCategory().getName()))
                .body("name", equalTo(pet.getName()))
                .body("photoUrls", equalTo(pet.getPhotoUrls()))
                .body("tags[0].id", equalTo(pet.getTags().get(0).getId().intValue()))
                .body("tags[0].name", equalTo(pet.getTags().get(0).getName()))
                .body("tags[1].id", equalTo(pet.getTags().get(1).getId().intValue()))
                .body("tags[1].name", equalTo(pet.getTags().get(1).getName()))
                .body("status", equalToIgnoringCase(pet.getStatus().getValue()));
    }

    public static void sendGetRequestForUpdatedPet(UpdatedPet pet) {
        given().pathParam("petId", pet.getId())
                .when().get("/pet/{petId}")
                .then().spec(ResponseSpec.spec(200))
                .body("category.id", equalTo(pet.getCategory().getId().intValue()))
                .body("category.name", equalTo(pet.getCategory().getName()))
                .body("name", equalTo(pet.getName()))
                .body("photoUrls", equalTo(pet.getPhotoUrls()))
                .body("tags[0].id", equalTo(pet.getTags().get(0).getId().intValue()))
                .body("tags[0].name", equalTo(pet.getTags().get(0).getName()))
                .body("tags[1].id", equalTo(pet.getTags().get(1).getId().intValue()))
                .body("tags[1].name", equalTo(pet.getTags().get(1).getName()))
                .body("status", equalToIgnoringCase(pet.getStatus().getValue()));
    }
}