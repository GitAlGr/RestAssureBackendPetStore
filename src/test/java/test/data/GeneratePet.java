package test.data;

import net.datafaker.Faker;
import test.module.PetStatuses;
import test.module.request.RequestCreatedPet;

import java.util.List;

public class GeneratePet {

    public static RequestCreatedPet generateNewPet() {
        RequestCreatedPet pet = new RequestCreatedPet();
        Faker faker = new Faker();

        Long randomId = faker.random().nextLong(1000000);

        String[] categoryNames = {"dog", "cat", "snake", "fish", "bird"};
        int ransomIndexOfCategoryName = faker.random().nextInt(categoryNames.length);
        String randomCategoryName = categoryNames[ransomIndexOfCategoryName];

        List<String> photoUrlsList = List.of("src/test/resources/15", "src/test/resources/German_Shepherd_(51729974027).jpg");

        String[] tagNames = {"angry", "friendly", "shy"};
        int randomTagNameIndex = faker.random().nextInt(tagNames.length);
        String randomTagName = tagNames[randomTagNameIndex];
        List<RequestCreatedPet.Tag> tags = List.of(new RequestCreatedPet.Tag(randomId, randomTagName), new RequestCreatedPet.Tag(randomId, randomTagName));

        PetStatuses[] statuses = PetStatuses.values();
        int randomIndexOfStatus = faker.random().nextInt(statuses.length);
        PetStatuses randomStatus = statuses[randomIndexOfStatus];

        pet.setId(randomId);
        pet.setCategory(new RequestCreatedPet.Category(randomId, randomCategoryName));
        pet.setName(faker.name().firstName());
        pet.setPhotoUrls(photoUrlsList);
        pet.setTags(tags);
        pet.setStatus(randomStatus);

        return pet;
    }
}