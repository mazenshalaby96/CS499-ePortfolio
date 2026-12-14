
# Software Design and Engineering

[Return to Homepage](./)

## Artifact Information

- Artifact: Inventory Management Application
- Original Course: CS 360 - Mobile Architecture and Programming
- Enhancement: Milestone Two
- Programming Language: Java
- Database: SQLite
- Development Environment: Android Studio

## Artifact Description

For my capstone project, I chose the Inventory Management Application that I created in my CS 360 Mobile Architecture and Programming course. I developed this Android application using Java and SQLite to manage inventory information. The application allows users to register an account, sign in, add items, check inventory quantities, make updates, and remove items when needed. The original application also included a feature that attempted to send an SMS notification when an item's quantity reached zero. I decided to use this project because it demonstrates how the user interface, programming logic, and database work together within an Android application.

## Enhancement Narrative

I selected this artifact because it allows me to show my software design and engineering skills while making improvements to a project I completed in a previous course. During my Module Two code review, I found several areas that needed improvement, including input validation, code structure, password security, and SMS notifications.

To address these issues, I created an InventoryInputValidator class to check item names and quantities before adding them to the database. I also added an InventoryItem class to organize inventory information and allow the application to work directly with item IDs and quantities instead of reading them from displayed text.

Another improvement involved password security, where I created a PasswordSecurity class that uses salted PBKDF2-HMAC-SHA256 hashing to protect new account passwords. I also updated LoginActivity by using ExecutorService to handle account creation and login in the background without affecting the main screen.

Finally, I changed the SMS feature so users can review the message and select a recipient instead of sending it automatically to a hardcoded phone number. I also removed the SEND_SMS permission because it was no longer needed.

## Key Improvements

| Component | Enhancement |
| --- | --- |
| InventoryInputValidator.java | Input validation |
| InventoryItem.java | Structured inventory objects |
| PasswordSecurity.java | Salted password hashing |
| LoginActivity.java | Background authentication |
| InventoryActivity.java | Improved inventory and SMS functionality |
| AndroidManifest.xml | Removed unnecessary SMS permission |

## Testing and Reflection

One of the challenges I faced was setting up my Android project in Visual Studio Code and making sure Gradle could connect to the Android SDK. I also had to fix coding errors involving the password security class and SMS functionality.

After fixing these problems, I was able to build the application and run it successfully on a Pixel 6 emulator. I tested account creation, correct and incorrect passwords, inventory operations, empty item names, and quantity validation.

I also checked the SQLite database to verify the password storage format without exposing actual passwords. The updated SMS feature allowed users to select a recipient when an item ran out of stock.

Through this experience, I learned that organizing code, handling errors properly, and testing different situations are important when improving an existing application.

## Course Outcome Alignment

- Outcome 1: Improved source code readability and maintainability through organized classes and documentation.
- Outcome 2: Communicated technical decisions through code review and written documentation.
- Outcome 3: Evaluated existing software and implemented appropriate design improvements.
- Outcome 4: Applied Java, Android Studio, SQLite, and functional testing techniques.
- Outcome 5: Improved password security, input validation, and application permissions.

## Instructor Feedback

The instructor confirmed that the enhancement explanation and supporting source code were provided successfully. No specific corrections were requested.

## Limitations and Future Improvements

At this milestone, database migration, user-specific inventory records, and quantity update reliability still required additional improvements. These areas were addressed in subsequent enhancements.

Automated testing, legacy password migration, and Android activity lifecycle management remain areas for future development.



## Source Code

The following links provide access to the original and enhanced versions of the Inventory Management Application for the Software Design and Engineering category.

### Browse Source Code

- [Original Java Source Code](https://github.com/mazenshalaby96/CS499-ePortfolio/tree/main/source-code/software-design/original)
- [Enhanced Java Source Code](https://github.com/mazenshalaby96/CS499-ePortfolio/tree/main/source-code/software-design/enhanced)

### Download Complete Projects

[Download Original and Enhanced Source Code (ZIP)](software-design-artifacts.zip)

The original source code is preserved for comparison, with a private phone number replaced by an example number for public sharing.



---

[Return to Homepage](./) | [Next: Algorithms and Data Structures](algorithms.html)
