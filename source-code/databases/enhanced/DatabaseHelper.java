package com.example.shalaby_mazen_modulesixsensorapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "InventoryApp.db";
    private static final int DATABASE_VERSION = 2;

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
    private static final String COLUMN_OWNER_ID = "user_id";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // Enable foreign keys
    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    // Create database tables
    @Override
    public void onCreate(SQLiteDatabase db) {
        String createUsersTable = "CREATE TABLE " + TABLE_USERS + " ("
                + COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_USERNAME + " TEXT NOT NULL UNIQUE, "
                + COLUMN_PASSWORD + " TEXT NOT NULL)";

        db.execSQL(createUsersTable);
        createInventoryTable(db);
    }

    // Create inventory table
    private void createInventoryTable(SQLiteDatabase db) {
        String createInventoryTable = "CREATE TABLE " + TABLE_INVENTORY + " ("
                + COLUMN_ITEM_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_ITEM_NAME + " TEXT NOT NULL CHECK(length(trim("
                + COLUMN_ITEM_NAME + ")) > 0), "
                + COLUMN_QUANTITY + " INTEGER NOT NULL CHECK("
                + COLUMN_QUANTITY + " >= 0), "
                + COLUMN_OWNER_ID + " INTEGER NOT NULL, "
                + "FOREIGN KEY (" + COLUMN_OWNER_ID + ") REFERENCES "
                + TABLE_USERS + "(" + COLUMN_USER_ID + ") ON DELETE CASCADE)";

        db.execSQL(createInventoryTable);

        // Create index
        db.execSQL("CREATE INDEX idx_inventory_owner ON "
                + TABLE_INVENTORY + "(" + COLUMN_OWNER_ID + ")");
    }

    // Upgrade database
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {

            // Preserve old inventory
            db.execSQL("ALTER TABLE " + TABLE_INVENTORY
                    + " RENAME TO inventory_legacy");

            createInventoryTable(db);
        }
    }

    // Register user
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

    // Verify login
    public int checkUser(String username, String password) {
        if (username == null || password == null) {
            return -1;
        }

        try {
            SQLiteDatabase db = this.getReadableDatabase();

            try (Cursor cursor = db.query(
                    TABLE_USERS,
                    new String[]{COLUMN_USER_ID, COLUMN_PASSWORD},
                    COLUMN_USERNAME + "=?",
                    new String[]{username.trim()},
                    null, null, null)) {

                if (!cursor.moveToFirst()) {
                    return -1;
                }

                int userId = cursor.getInt(0);
                String storedHash = cursor.getString(1);

                if (storedHash != null
                        && PasswordSecurity.verifyPassword(password, storedHash)) {
                    return userId;
                }

                return -1;
            }

        } catch (Exception e) {
            android.util.Log.e("DatabaseHelper",
                    "Authentication failed", e);
            return -1;
        }
    }

        // Add item
    public boolean insertItem(int userId, String itemName, int quantity) {
        if (userId <= 0
                || InventoryInputValidator.validateName(itemName) != null
                || quantity < 0) {
            return false;
        }

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_OWNER_ID, userId);
        values.put(COLUMN_ITEM_NAME, itemName.trim());
        values.put(COLUMN_QUANTITY, quantity);

        long result = db.insert(TABLE_INVENTORY, null, values);
        return result != -1;
    }

    // Retrieve user items
    public Cursor getAllItems(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();

        return db.query(
                TABLE_INVENTORY,
                null,
                COLUMN_OWNER_ID + "=?",
                new String[]{String.valueOf(userId)},
                null, null, null);
    }

    // Update quantity
    public boolean updateItemQuantity(int userId, int itemId, int quantity) {
        if (userId <= 0 || quantity < 0) {
            return false;
        }

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_QUANTITY, quantity);

        int result = db.update(
                TABLE_INVENTORY,
                values,
                COLUMN_ITEM_ID + "=? AND " + COLUMN_OWNER_ID + "=?",
                new String[]{
                        String.valueOf(itemId),
                        String.valueOf(userId)
                });

        return result > 0;
    }

    // Reduce quantity
    public boolean decrementItemQuantity(int userId, int itemId) {
        if (userId <= 0) {
            return false;
        }

        SQLiteDatabase db = this.getWritableDatabase();

        String sql = "UPDATE " + TABLE_INVENTORY
                + " SET " + COLUMN_QUANTITY + " = "
                + COLUMN_QUANTITY + " - 1"
                + " WHERE " + COLUMN_ITEM_ID + " = ?"
                + " AND " + COLUMN_OWNER_ID + " = ?"
                + " AND " + COLUMN_QUANTITY + " > 0";

        SQLiteStatement statement = db.compileStatement(sql);

        try {
            statement.bindLong(1, itemId);
            statement.bindLong(2, userId);

            return statement.executeUpdateDelete() > 0;

        } finally {
            statement.close();
        }
    }

    // Delete item
    public boolean deleteItem(int userId, int itemId) {
        if (userId <= 0) {
            return false;
        }

        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                TABLE_INVENTORY,
                COLUMN_ITEM_ID + "=? AND " + COLUMN_OWNER_ID + "=?",
                new String[]{
                        String.valueOf(itemId),
                        String.valueOf(userId)
                });

        return result > 0;
    }
}