package test.module.response;

import test.module.OrderStatuses;

import java.time.Instant;

public class ResponseCreatedOrder {

    private Long id;
    private Long petId;
    private int quantity;
    private Instant shipDate;
    private OrderStatuses status;
    private boolean isComplete;

    public ResponseCreatedOrder() {
    }

    public ResponseCreatedOrder(Long id, Long petId, int quantity, Instant shipDate, OrderStatuses status, boolean isComplete) {
        this.id = id;
        this.petId = petId;
        this.quantity = quantity;
        this.shipDate = shipDate;
        this.status = status;
        this.isComplete = isComplete;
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

    public Instant getShipDate() {
        return shipDate;
    }

    public void setShipDate(Instant shipDate) {
        this.shipDate = shipDate;
    }

    public OrderStatuses getStatus() {
        return status;
    }

    public void setStatus(OrderStatuses status) {
        this.status = status;
    }

    public boolean isComplete() {
        return isComplete;
    }

    public void setComplete(boolean complete) {
        isComplete = complete;
    }
}
