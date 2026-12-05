package test.data;

import net.datafaker.Faker;
import test.module.request.RequestCreatedUser;

public class GenerateUser {

    public static RequestCreatedUser generateNewUser() {
        RequestCreatedUser user = new RequestCreatedUser();
        Faker faker = new Faker();

        user.setId(faker.random().nextLong(1000000));
        user.setUsername(faker.credentials().username());
        user.setFirstName(faker.name().firstName());
        user.setLastName(faker.name().lastName());
        user.setEmail(faker.internet().emailAddress());
        user.setPassword(faker.credentials().password());
        user.setPhone(faker.phoneNumber().phoneNumber());
        user.setUserStatus(faker.random().nextInt(10));

        return user;
    }
}