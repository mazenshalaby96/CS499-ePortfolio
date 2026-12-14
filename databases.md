
# Databases

[Return to Homepage](./)

## Artifact Information

- Artifact: Inventory Management Application
- Original Course: CS 360 - Mobile Architecture and Programming
- Enhancement: Milestone Four
- Programming Language: Java
- Database: SQLite
- Development Environment: Android Studio

## Artifact Description

The artifact I selected for the database enhancement is the Inventory Management Application that I originally developed during CS 360: Mobile Architecture and Programming. The application was created using Java and SQLite to allow users to create accounts, log in, add inventory items, and manage item quantities.

I previously improved this application in the software design and engineering and algorithms and data structures categories. For this milestone, I focused on improving the database structure, data security, and reliability.

## Enhancement Narrative

I selected this artifact for my ePortfolio because it demonstrates my ability to work with databases and manage application data.

One of the main issues with the previous version was that inventory records were not associated with individual user accounts. To address this issue, I added a user ID to the inventory table and established a foreign key relationship between the users and inventory tables.

I also updated the database operations to ensure that users could only retrieve and modify their own inventory items. Additional improvements included database constraints, indexing, and a migration process that preserved existing records when upgrading the database from version one to version two.

The foreign key relationship and database constraints helped improve data integrity, while user-specific database operations improved data privacy. I also added an index to support more efficient inventory retrieval.

Therefore, these improvements demonstrate my ability to identify existing design issues and develop solutions that improve the application.

## Key Improvements

| Component | Enhancement |
| --- | --- |
| Database version | Upgraded from version 1 to version 2 |
| User ID | Associates inventory records with individual accounts |
| Foreign keys | Maintains relationships between users and inventory |
| CRUD operations | Restricts inventory operations to individual users |
| Database migration | Preserves previous inventory records |
| CHECK constraints | Rejects negative quantities and empty item names |
| Database indexing | Supports user-specific inventory retrieval |
| Legacy inventory table | Preserves records from the previous database version |

## Database Design

The enhanced database establishes a one-to-many relationship between the users and inventory tables. Each user can have multiple inventory items, while each inventory item belongs to one user.

The database also enforces foreign key relationships and validation constraints to maintain data integrity.

The migration process preserves previous inventory records in a separate legacy table instead of deleting them during the database upgrade.

## Testing Results

| Test | Result |
| --- | --- |
| First user's inventory | Passed |
| Second user's inventory | Passed |
| Returning to the first account | Passed |
| Database version migration | Passed |
| Legacy inventory preservation | Passed |
| Foreign key integrity check | No violations found |
| Database index verification | Passed |
| Negative quantity rejection | Passed |
| Invalid user ID rejection | Passed |
| Empty item name rejection | Passed |

## Testing and Reflection

During the enhancement process, I learned more about relational databases, foreign keys, database migration, and data validation.

One of the challenges was changing the database structure without losing existing information. I addressed this issue by preserving the original inventory records in a separate table before creating the enhanced inventory table.

I tested the application using two different accounts to verify that their inventory records remained separate. I also tested the SQLite constraints directly to confirm that invalid user IDs, negative quantities, and empty item names were rejected.

These improvements helped me better understand the importance of database design, security, and testing when developing reliable software applications.

## Course Outcome Alignment

- Outcome 1: Improved database organization and documentation to support maintainability and technical decision-making.
- Outcome 2: Communicated database design decisions and testing results through written documentation and visual evidence.
- Outcome 3: Designed and evaluated database solutions using relational database principles.
- Outcome 4: Applied SQLite, Java, database migration, indexing, and iterative testing techniques.
- Outcome 5: Improved data privacy, access control, validation, and database integrity.

## Instructor Feedback

The instructor provided positive feedback on the database enhancements. No specific corrections were requested.

## Limitations and Future Improvements

Although the migration preserves previous inventory records, legacy records remain in a separate table because the original database did not associate them with individual users.

Future improvements could include a secure process for assigning legacy records to authorized users, automated database testing, and query performance benchmarking.


## Testing Screenshots

### Test 1 - First User Inventory

The first account displays its own inventory records.

![First User Inventory](test-1-user-inventory.webp.png)

### Test 2 - Second User Inventory

The second account displays a separate set of inventory records.

![Second User Inventory](test-2-user-inventory.webp.png)

### Test 3 - User Inventory Verification

Returning to the first account confirms that its inventory records remain separate.

![User Inventory Verification](test-3-user-inventory.webp.png)

### Test 4 - Database Migration

The database was successfully upgraded to version 2 while preserving previous inventory records in the legacy table.

![Database Migration](test-4-database-migration.webp.png)

### Test 5 - Database Structure

The database verification confirms foreign key relationships, indexing, validation constraints, and no foreign key violations.

![Database Structure](test-5-database-structure.webp.png)

### Test 6 - Database Constraints

Testing confirms that negative quantities, invalid user IDs, and empty item names are rejected by the database.

![Database Constraints](test-6-database-constraint.webp.png)


## Source Code

The following links provide access to the original and enhanced versions of the Inventory Management Application for the Databases category.

### Browse Source Code

- [Original Java Source Code](https://github.com/mazenshalaby96/CS499-ePortfolio/tree/main/source-code/databases/original)
- [Enhanced Java Source Code](https://github.com/mazenshalaby96/CS499-ePortfolio/tree/main/source-code/databases/enhanced)

### Download Complete Projects

[Download Original and Enhanced Source Code (ZIP)](databases-artifacts.zip)

These files demonstrate database migration, foreign key relationships, user-specific inventory operations, indexing, database constraints, and improved data security.



---

[Return to Homepage](./) | [Previous: Algorithms and Data Structures](algorithms.html)
