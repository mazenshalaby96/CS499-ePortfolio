package com.example.shalaby_mazen_modulesixsensorapp;

/** Typed inventory record: display formatting is not used to recover database IDs. */
public final class InventoryItem {
    private final int id;
    private final String name;
    private final int quantity;

    public InventoryItem(int id, String name, int quantity) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }

    @Override
    public String toString() {
        return "ID: " + id + " | " + name + " | Qty: " + quantity;
    }
}
