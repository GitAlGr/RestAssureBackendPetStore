package test.data;

import net.datafaker.Faker;
import test.module.PetStatuses;
import test.module.request.RequestCreatedPet;
import test.module.update.UpdatedPet;

import java.util.List;

public class GenerateUpdatedPet {

    public static UpdatedPet generateUpdatedPet(RequestCreatedPet pet) {
        UpdatedPet updatedPet = new UpdatedPet();
        Faker faker = new Faker();

        Long randomId = faker.random().nextLong(1000000);

        String[] categoryNames = {"dog", "cat", "snake", "fish", "bird"};
        int ransomIndexOfCategoryName = faker.random().nextInt(categoryNames.length);
        String randomCategoryName = categoryNames[ransomIndexOfCategoryName];

        List<String> photoUrlsList = List.of("src/test/resources/15", "src/test/resources/German_Shepherd_(51729974027).jpg");

        String[] tagNames = {"angry", "friendly", "shy"};
        int randomTagNameIndex = faker.random().nextInt(tagNames.length);
        String randomTagName = tagNames[randomTagNameIndex];
        List<UpdatedPet.Tag> tags = List.of(new UpdatedPet.Tag(randomId, randomTagName), new UpdatedPet.Tag(randomId, randomTagName));

        PetStatuses[] statuses = PetStatuses.values();
        int randomIndexOfStatus = faker.random().nextInt(statuses.length);
        PetStatuses randomStatus = statuses[randomIndexOfStatus];

        updatedPet.setId(pet.getId());
        updatedPet.setCategory(new UpdatedPet.Category(randomId, randomCategoryName));
        updatedPet.setName(faker.name().firstName());
        updatedPet.setPhotoUrls(photoUrlsList);
        updatedPet.setTags(tags);
        updatedPet.setStatus(randomStatus);

        return updatedPet;
    }
}