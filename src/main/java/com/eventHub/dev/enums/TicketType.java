package com.eventHub.dev.enums;

public enum TicketType {
    VIP(100),
    REGULAR(50);

    private final int price;

    TicketType(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }
}
