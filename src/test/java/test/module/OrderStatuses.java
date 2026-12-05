package test.module;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum OrderStatuses {

    PLACED("placed"), APPROVED("approved"), DELIVERED("delivered");

    private final String value;

    OrderStatuses(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return this.value;
    }

    @JsonCreator
    public static OrderStatuses fromValue(String value) {
        for (OrderStatuses statuses : values()) {
            if (statuses.value.equalsIgnoreCase(value)) return statuses;
        }
        throw new IllegalArgumentException("Unknown order status" + value);
    }
}