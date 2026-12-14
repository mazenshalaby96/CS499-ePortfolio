package com.example.shalaby_mazen_modulesixsensorapp;

import android.database.Cursor;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class InventoryActivity extends AppCompatActivity {

    EditText editItemName, editQuantity;
    Button buttonAddItem;
    ListView listViewItems;
    DatabaseHelper db;
    ArrayList<String> itemList;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inventory);

        editItemName = findViewById(R.id.editItemName);
        editQuantity = findViewById(R.id.editQuantity);
        buttonAddItem = findViewById(R.id.buttonAddItem);
        listViewItems = findViewById(R.id.listViewItems);

        db = new DatabaseHelper(this);

        itemList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, itemList);
        listViewItems.setAdapter(adapter);

        loadItems();

        buttonAddItem.setOnClickListener(view -> {
            String itemName = editItemName.getText().toString();
            String quantityText = editQuantity.getText().toString();

            if (itemName.isEmpty() || quantityText.isEmpty()) {
                Toast.makeText(InventoryActivity.this, "Enter item name and quantity", Toast.LENGTH_SHORT).show();
            } else {
                int quantity = Integer.parseInt(quantityText);

                boolean success = db.insertItem(itemName, quantity);

                if (success) {
                    if (quantity == 0) {
                        sendSMS("Item " + itemName + " is out of stock!");
                    }

                    Toast.makeText(InventoryActivity.this, "Item added", Toast.LENGTH_SHORT).show();
                    editItemName.setText("");
                    editQuantity.setText("");
                    loadItems();
                } else {
                    Toast.makeText(InventoryActivity.this, "Error adding item", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Delete on normal tap
        listViewItems.setOnItemClickListener((parent, view, position, id) -> {
            String item = itemList.get(position);

            int itemId = Integer.parseInt(item.split("\\|")[0].replace("ID:", "").trim());

            boolean deleted = db.deleteItem(itemId);

            if (deleted) {
                Toast.makeText(InventoryActivity.this, "Item deleted", Toast.LENGTH_SHORT).show();
                loadItems();
            }
        });

        // Update quantity on long press
        listViewItems.setOnItemLongClickListener((parent, view, position, id) -> {
            String item = itemList.get(position);

            int itemId = Integer.parseInt(item.split("\\|")[0].replace("ID:", "").trim());
            int currentQty = Integer.parseInt(item.split("Qty:")[1].trim());

            if (currentQty > 0) {
                int newQty = currentQty - 1;

                boolean updated = db.updateItemQuantity(itemId, newQty);

                if (updated) {
                    if (newQty == 0) {
                        sendSMS("Item is out of stock!");
                    }

                    Toast.makeText(InventoryActivity.this, "Quantity updated", Toast.LENGTH_SHORT).show();
                    loadItems();
                } else {
                    Toast.makeText(InventoryActivity.this, "Update failed", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(InventoryActivity.this, "Quantity is already 0", Toast.LENGTH_SHORT).show();
            }

            return true;
        });
    }

    private void loadItems() {
        itemList.clear();
        Cursor cursor = db.getAllItems();

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String name = cursor.getString(1);
                int quantity = cursor.getInt(2);

                itemList.add("ID: " + id + " | " + name + " | Qty: " + quantity);
            } while (cursor.moveToNext());
        }

        cursor.close();
        adapter.notifyDataSetChanged();
    }

    private void sendSMS(String message) {
        try {
            SmsManager smsManager = SmsManager.getDefault();
            smsManager.sendTextMessage("2025550100", null, message, null, null);
            Toast.makeText(this, "SMS sent", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "SMS failed", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }
}