package com.example.shalaby_mazen_modulesixsensorapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "InventoryApp.db";
    private static final int DATABASE_VERSION = 1;

    // User table
    private static final String TABLE_USERS = "users";
    private static final String COLUMN_USER_ID = "user_id";
    private static final String COLUMN_USERNAME = "username";
    private static final String COLUMN_PASSWORD = "password";

    // Inventory table
    private static final String TABLE_INVENTORY = "inventory";
    private static final String COLUMN_ITEM_ID = "item_id";
    private static final String COLUMN_ITEM_NAME = "item_name";
    private static final String COLUMN_QUANTITY = "quantity";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createUsersTable = "CREATE TABLE " + TABLE_USERS + " ("
                + COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_USERNAME + " TEXT UNIQUE, "
                + COLUMN_PASSWORD + " TEXT)";

        String createInventoryTable = "CREATE TABLE " + TABLE_INVENTORY + " ("
                + COLUMN_ITEM_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_ITEM_NAME + " TEXT, "
                + COLUMN_QUANTITY + " INTEGER)";

        db.execSQL(createUsersTable);
        db.execSQL(createInventoryTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVENTORY);
        onCreate(db);
    }

    
public boolean insertUser(String username, String password) {
    if (username == null || username.trim().isEmpty()
            || password == null || password.isEmpty()) {
        return false;
    }

    try {
        String hashedPassword = PasswordSecurity.hashPassword(password);

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_USERNAME, username.trim());
        values.put(COLUMN_PASSWORD, hashedPassword);

        long result = db.insert(TABLE_USERS, null, values);
        return result != -1;

    } catch (Exception e) {
        android.util.Log.e("DatabaseHelper",
                "Account creation failed", e);
        return false;
    }
}

public boolean checkUser(String username, String password) {
    if (username == null || password == null) {
        return false;
    }

    SQLiteDatabase db = this.getReadableDatabase();

    try (Cursor cursor = db.query(
            TABLE_USERS,
            new String[]{COLUMN_PASSWORD},
            COLUMN_USERNAME + "=?",
            new String[]{username.trim()},
            null, null, null)) {

        if (!cursor.moveToFirst()) {
            return false;
        }

        String storedHash = cursor.getString(0);

        return storedHash != null &&
                PasswordSecurity.verifyPassword(password, storedHash);

    } catch (Exception e) {
        android.util.Log.e("DatabaseHelper",
                "Authentication failed", e);
        return false;
    }
}


    public boolean insertItem(String itemName, int quantity) {
        if (InventoryInputValidator.validateName(itemName) != null || quantity < 0) {
            return false;
        }
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ITEM_NAME, itemName);
        values.put(COLUMN_QUANTITY, quantity);

        long result = db.insert(TABLE_INVENTORY, null, values);
        return result != -1;
    }

    public Cursor getAllItems() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_INVENTORY, null);
    }

    
    public boolean updateItemQuantity(int itemId, int quantity) {
        if (quantity < 0) {
            return false;
        }

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_QUANTITY, quantity);

        int result = db.update(TABLE_INVENTORY, values,
                COLUMN_ITEM_ID + "=?",
                new String[]{String.valueOf(itemId)});

        return result > 0;
    }

    // Reduce item quantity safely in one database operation.
    public boolean decrementItemQuantity(int itemId) {
        SQLiteDatabase db = this.getWritableDatabase();

        String sql = "UPDATE " + TABLE_INVENTORY
                + " SET " + COLUMN_QUANTITY + " = "
                + COLUMN_QUANTITY + " - 1"
                + " WHERE " + COLUMN_ITEM_ID + " = ?"
                + " AND " + COLUMN_QUANTITY + " > 0";

        android.database.sqlite.SQLiteStatement statement =
                db.compileStatement(sql);

        try {
            statement.bindLong(1, itemId);
            return statement.executeUpdateDelete() > 0;
        } finally {
            statement.close();
        }
    }

    public boolean deleteItem(int itemId) {
        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(TABLE_INVENTORY,
                COLUMN_ITEM_ID + "=?",
                new String[]{String.valueOf(itemId)});

        return result > 0;
    }
}

