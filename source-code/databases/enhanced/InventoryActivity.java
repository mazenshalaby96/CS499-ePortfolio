package com.example.shalaby_mazen_modulesixsensorapp;

import android.database.Cursor;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.content.ActivityNotFoundException;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Spinner;
import android.widget.AdapterView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;

public class InventoryActivity extends AppCompatActivity {

    EditText editItemName, editQuantity;
    Button buttonAddItem;
    ListView listViewItems;
    DatabaseHelper db;

    ArrayList<InventoryItem> itemList;
    ArrayList<InventoryItem> allItems;
    ArrayAdapter<InventoryItem> adapter;

    EditText editSearch;
    Spinner spinnerSort;

    private int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Get user ID
        userId = getIntent().getIntExtra("user_id", -1);

        if (userId <= 0) {
            Toast.makeText(this,
                    "Please log in",
                    Toast.LENGTH_SHORT).show();

            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_inventory);

        editItemName = findViewById(R.id.editItemName);
        editQuantity = findViewById(R.id.editQuantity);
        buttonAddItem = findViewById(R.id.buttonAddItem);
        listViewItems = findViewById(R.id.listViewItems);
        editSearch = findViewById(R.id.editSearch);
        spinnerSort = findViewById(R.id.spinnerSort);

        db = new DatabaseHelper(this);

        allItems = new ArrayList<>();
        itemList = new ArrayList<>();

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                itemList
        );

        listViewItems.setAdapter(adapter);

        // Sort options
        String[] sortOptions = {
                "Name (A-Z)",
                "Name (Z-A)",
                "Quantity (Low to High)",
                "Quantity (High to Low)"
        };

        ArrayAdapter<String> sortAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                sortOptions
        );

        sortAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerSort.setAdapter(sortAdapter);

        spinnerSort.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            android.view.View view,
                            int position,
                            long id) {

                        filterAndSortItems();
                    }

                    @Override
                    public void onNothingSelected(
                            AdapterView<?> parent) {
                    }
                }
        );

        // Search items
        editSearch.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(
                    CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s, int start, int before, int count) {

                filterAndSortItems();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        loadItems();

        // Add item
        buttonAddItem.setOnClickListener(view -> {

            String itemName = editItemName.getText()
                    .toString().trim();

            String quantityText = editQuantity.getText()
                    .toString();

            String nameError =
                    InventoryInputValidator.validateName(itemName);

            Integer quantity =
                    InventoryInputValidator.parseQuantity(quantityText);

            if (nameError != null) {
                editItemName.setError(nameError);
                return;
            }

            if (quantity == null) {
                editQuantity.setError(
                        "Enter a whole number of zero or more");
                return;
            }

            boolean success = db.insertItem(
                    userId, itemName, quantity);

            if (success) {

                if (quantity == 0) {
                    sendSMS("Item " + itemName + " is out of stock!");
                }

                Toast.makeText(this,
                        "Item added",
                        Toast.LENGTH_SHORT).show();

                editItemName.setText("");
                editQuantity.setText("");

                loadItems();

            } else {
                Toast.makeText(this,
                        "Error adding item",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Delete item
        listViewItems.setOnItemClickListener(
                (parent, view, position, id) -> {

                    InventoryItem item = itemList.get(position);

                    if (db.deleteItem(userId, item.getId())) {

                        Toast.makeText(this,
                                "Item deleted",
                                Toast.LENGTH_SHORT).show();

                        loadItems();

                    } else {
                        Toast.makeText(this,
                                "Delete failed",
                                Toast.LENGTH_SHORT).show();
                    }
                });

        // Reduce quantity
        listViewItems.setOnItemLongClickListener(
                (parent, view, position, id) -> {

                    InventoryItem item = itemList.get(position);

                    if (item.getQuantity() <= 0) {
                        Toast.makeText(this,
                                "Quantity is already 0",
                                Toast.LENGTH_SHORT).show();

                        return true;
                    }

                    if (db.decrementItemQuantity(
                            userId, item.getId())) {

                        int newQuantity = item.getQuantity() - 1;

                        if (newQuantity == 0) {
                            sendSMS("Item " + item.getName()
                                    + " is out of stock!");
                        }

                        Toast.makeText(this,
                                "Quantity updated",
                                Toast.LENGTH_SHORT).show();

                        loadItems();

                    } else {
                        Toast.makeText(this,
                                "Quantity could not be reduced",
                                Toast.LENGTH_SHORT).show();

                        loadItems();
                    }

                    return true;
                });
    }

    // Load user items
    private void loadItems() {

        allItems.clear();

        Cursor cursor = db.getAllItems(userId);

        try {
            while (cursor.moveToNext()) {

                allItems.add(new InventoryItem(
                        cursor.getInt(
                                cursor.getColumnIndexOrThrow("item_id")),
                        cursor.getString(
                                cursor.getColumnIndexOrThrow("item_name")),
                        cursor.getInt(
                                cursor.getColumnIndexOrThrow("quantity"))
                ));
            }

        } finally {
            cursor.close();
        }

        filterAndSortItems();
    }

    // Filter and sort
    private void filterAndSortItems() {

        String query = editSearch.getText()
                .toString()
                .trim()
                .toLowerCase(Locale.ROOT);

        itemList.clear();

        for (InventoryItem item : allItems) {

            if (item.getName()
                    .toLowerCase(Locale.ROOT)
                    .contains(query)) {

                itemList.add(item);
            }
        }

        int sortMode = spinnerSort.getSelectedItemPosition();

        Comparator<InventoryItem> comparator;

        switch (sortMode) {

            case 1:
                comparator = (a, b) ->
                        b.getName().compareToIgnoreCase(a.getName());
                break;

            case 2:
                comparator = Comparator.comparingInt(
                        InventoryItem::getQuantity);
                break;

            case 3:
                comparator = (a, b) ->
                        Integer.compare(
                                b.getQuantity(),
                                a.getQuantity());
                break;

            case 0:
            default:
                comparator = (a, b) ->
                        a.getName().compareToIgnoreCase(b.getName());
                break;
        }

        Collections.sort(
                itemList,
                comparator.thenComparingInt(InventoryItem::getId));

        adapter.notifyDataSetChanged();
    }

    // Prepare SMS
    private void sendSMS(String message) {

        Intent smsIntent = new Intent(Intent.ACTION_SENDTO);

        smsIntent.setData(Uri.parse("smsto:"));
        smsIntent.putExtra("sms_body", message);

        try {
            startActivity(smsIntent);

            Toast.makeText(this,
                    "Review the message before sending",
                    Toast.LENGTH_SHORT).show();

        } catch (ActivityNotFoundException e) {

            Toast.makeText(this,
                    "No messaging application available",
                    Toast.LENGTH_SHORT).show();
        }
    }

    // Close database
    @Override
    protected void onDestroy() {

        if (db != null) {
            db.close();
        }

        super.onDestroy();
    }
}