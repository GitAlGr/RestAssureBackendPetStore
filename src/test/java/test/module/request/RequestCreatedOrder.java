package test.module.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import test.module.OrderStatuses;

import java.time.Instant;

public class RequestCreatedOrder {

    private Long id;
    private Long petId;
    private int quantity;
    private String shipDate;
    private OrderStatuses status;
    @JsonProperty("complete")
    private boolean complete;

    public RequestCreatedOrder() {
    }

    public RequestCreatedOrder(Long id, Long petId, int quantity, String shipDate, OrderStatuses status, boolean complete) {
        this.id = id;
        this.petId = petId;
        this.quantity = quantity;
        this.shipDate = shipDate;
        this.status = status;
        this.complete = complete;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPetId() {
        return petId;
    }

    public void setPetId(Long petId) {
        this.petId = petId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getShipDate() {
        return shipDate;
    }

    public void setShipDate(String shipDate) {
        this.shipDate = shipDate;
    }

    public OrderStatuses getStatus() {
        return status;
    }

    public void setStatus(OrderStatuses status) {
        this.status = status;
    }

    public boolean isComplete() {
        return complete;
    }

    public void setComplete(boolean complete) {
        complete = complete;
    }
}
