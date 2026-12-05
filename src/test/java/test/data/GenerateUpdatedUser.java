package test.data;

import net.datafaker.Faker;
import test.module.request.RequestCreatedUser;
import test.module.update.UpdatedUser;

public class GenerateUpdatedUser {

    public static UpdatedUser generateUpdatedUser(RequestCreatedUser user){
        UpdatedUser updatedUser = new UpdatedUser();
        Faker faker = new Faker();

        updatedUser.setId(user.getId());
        updatedUser.setUsername(faker.credentials().username());
        updatedUser.setFirstName(faker.name().firstName());
        updatedUser.setLastName(faker.name().lastName());
        updatedUser.setEmail(faker.internet().emailAddress());
        updatedUser.setPassword(faker.credentials().password());
        updatedUser.setPhone(faker.phoneNumber().phoneNumber());
        updatedUser.setUserStatus(faker.random().nextInt(10));

        return updatedUser;
    }
}
