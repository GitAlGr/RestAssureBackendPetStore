package test.data;

import net.datafaker.Faker;
import test.module.OrderStatuses;
import test.module.request.RequestCreatedOrder;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

public class GenerateOrder {

    public static RequestCreatedOrder generateNewOrder() {
        RequestCreatedOrder order = new RequestCreatedOrder();
        Faker faker = new Faker();

        OrderStatuses[] statuses = OrderStatuses.values();
        int randomIndexOfStatus = faker.random().nextInt(statuses.length);
        OrderStatuses randomStatus = statuses[randomIndexOfStatus];

        order.setId(faker.random().nextLong(1000000));
        order.setPetId(faker.random().nextLong(1000000));
        order.setQuantity(faker.random().nextInt(1000));
        order.setShipDate(OffsetDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        order.setStatus(randomStatus);
        order.setComplete(faker.random().nextBoolean());

        return order;
    }
}