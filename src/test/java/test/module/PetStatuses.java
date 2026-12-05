package test.module;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum PetStatuses {
    AVAILABLE("available"), PENDING("pending"), SOLD("sold");

    private final String value;

    PetStatuses(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue(){
        return this.value;
    }

    @JsonCreator
    public static PetStatuses fromValue(String value){
        for (PetStatuses s: values()){
            if (s.value.equalsIgnoreCase(value)) return s;
        }
        throw new IllegalArgumentException("Unknown pet status: " + value);
    }

}
