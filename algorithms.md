
# Algorithms and Data Structures

[Return to Homepage](./)

## Artifact Information

- Artifact: Inventory Management Application
- Original Course: CS 360 - Mobile Architecture and Programming
- Enhancement: Milestone Three
- Programming Language: Java
- Database: SQLite
- Development Environment: Android Studio

## Artifact Description

The artifact I chose is an Android Inventory Management Application that I developed in my CS 360 Mobile Architecture and Programming course. The application allows users to register, log in, add inventory items, check their quantities, and update or delete items. It also allows users to prepare text messages when an item runs out of stock.

I selected this application because I wanted to improve how inventory items are managed and organized. During Milestone Two, I made improvements to the application's design and security. For this milestone, I focused on enhancing its algorithms and data structures.

## Enhancement Narrative

For this milestone, I improved the application by adding search and sorting features. I used two ArrayLists to manage the inventory data, with one storing all the items retrieved from the SQLite database and the other displaying the matching results.

I added a search function that allows users to find items by entering their names instead of looking through the entire inventory list. I also included sorting options that allow users to organize items alphabetically or by quantity using Java comparators.

I also improved how the application updates inventory quantities. Before this enhancement, the application calculated the remaining quantity and then updated the database. I changed this process so the database reduces the quantity directly and only when the item has more than zero available.

Therefore, these improvements help users find and organize inventory items more easily while improving the reliability of quantity changes.

## Key Improvements

| Component | Enhancement |
| --- | --- |
| ArrayLists | Separate complete inventory records from filtered results |
| Search algorithm | Find inventory items by name |
| Java comparators | Sort inventory items alphabetically or by quantity |
| DatabaseHelper.java | Conditional quantity decrement |
| InventoryActivity.java | Integrated searching, filtering, and sorting |

## Algorithm Analysis and Design Trade-offs

The search algorithm examines inventory items to identify matching names. This requires O(n) time for a collection containing n items.

Comparator-based sorting generally requires O(n log n) time in the worst case. Maintaining separate ArrayLists requires additional memory but allows the application to preserve the complete inventory collection while displaying filtered results.

Performing quantity reductions directly in the database also reduces reliance on potentially outdated information displayed in the user interface.

These improvements prioritize correctness, usability, and maintainability. Formal performance benchmarking remains an opportunity for future improvement.

## Testing and Reflection

One challenge I faced was setting up the Android project after moving it to a different folder. At first, Gradle could not find the Android SDK, so I had to update the project settings.

I also encountered an XML formatting error and an issue with OneDrive interfering with Gradle build files. I resolved these problems by correcting the XML file and moving the project to a local folder outside OneDrive.

After resolving these issues, I successfully built the application and installed it on a Pixel 6 emulator. I tested the inventory quantity feature and confirmed that it could decrease to zero without going below zero. I also tested the search feature and sorting items from the lowest to highest quantity.

These challenges helped me learn more about troubleshooting Android applications, selecting appropriate data structures, and testing software functionality.

## Course Outcome Alignment

- Outcome 1: Improved code organization to support maintainability and knowledge sharing.
- Outcome 2: Documented algorithmic decisions, technical challenges, and testing results.
- Outcome 3: Applied algorithmic principles, data structures, and design trade-offs.
- Outcome 4: Used Java collections, comparators, SQLite, and iterative testing.
- Outcome 5: Improved data integrity by preventing negative inventory quantities.

## Instructor Feedback

The instructor confirmed that all milestone requirements were met. No specific corrections were requested.

## Limitations and Future Improvements

Although the enhancements worked during manual testing, automated testing would help improve application reliability. Future improvements could also include database-level filtering, pagination, and performance benchmarking using larger inventory datasets.



## Source Code

The following links provide access to the original and enhanced versions of the Inventory Management Application for the Algorithms and Data Structures category.

### Browse Source Code

- [Original Java Source Code](https://github.com/mazenshalaby96/CS499-ePortfolio/tree/main/source-code/algorithms/original)
- [Enhanced Java Source Code](https://github.com/mazenshalaby96/CS499-ePortfolio/tree/main/source-code/algorithms/enhanced)

### Download Complete Projects

[Download Original and Enhanced Source Code (ZIP)](algorithms-artifacts.zip)

These files demonstrate searching, filtering, sorting, structured inventory collections, and conditional quantity updates.



---

[Return to Homepage](./) | [Previous: Software Design and Engineering](software-design.html) | [Next: Databases](databases.html)
