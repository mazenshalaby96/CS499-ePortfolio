package com.example.shalaby_mazen_modulesixsensorapp;

/** Pure Java validation logic so invalid input can be tested without an Android device. */
public final class InventoryInputValidator {
    private InventoryInputValidator() { }

    public static String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Enter an item name";
        }
        return null;
    }

    public static Integer parseQuantity(String text) {
        if (text == null || text.trim().isEmpty()) {
            return null;
        }
        try {
            int value = Integer.parseInt(text.trim());
            return value >= 0 ? value : null;
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}
