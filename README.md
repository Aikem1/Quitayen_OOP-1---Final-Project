# Personal Library Manager
Name: Quitayen, Mike Lawrence M.
Subject & Section: CSIT227, G8
## Description
A Desktop Application to manage Books and Magazines, built using Intellij. This is my OOP Java Swing Project.
## Features
- **Add, Edit, and Delete Items**
- **Borrow and Return Tracking**
- **Search and Sort**
- **Item Details View**
- **Input Validation**
- **File Persistence**
## How To Use
1. Install JDK 17 or newer.
2. Clone this repository:
```bash
git clone https://github.com/your-username/your-repo.git
```
3. Open the folder in IntelliJ IDEA.
4. Open src/com/library/Main.java and click the green Run button next to main.
   ## Project Structure
```text
Quitayen_OOP 1 - Final Project/
├── .gitignore
├── README.md
├── docs/
│   ├── screenshot.png
│   └── uml.png
└── src/
    └── com/
        └── library/
            ├── Main.java
            ├── model/
            │   ├── Book.java
            │   ├── Borrowable.java
            │   ├── LibraryItem.java
            │   └── Magazine.java
            ├── service/
            │   └── Library.java
            └── ui/
                └── MainFrame.java
```
## Screenshot
![Application Screenshot](docs/screenshot.png)
## UML
![UML Class Diagram](docs/uml.png)
# Reflection
The hardest part of the project was making the Swing GUI especially when it came to connecting the Swing interface cleanly to the model and service classes so table selections, user input mistakes, and UI updates don't cause bugs. Converting selected table rows back to model indices, validating text fields and numeric years before creating or updating items, and handling file saving and loading carefully took trial and error. Keeping the code focused strictly on the required features while maintaining clean structure also required discipline.

Through this project, I learned how to separate responsibilities across packages (model, service, and ui) so data logic stays decoupled from Swing components. I also gained practical experience managing collections with ArrayList, handling exceptions and user dialogs with JOptionPane, and organizing incremental progress in Git and GitHub.

### Each core OOP principle was used in the application:

- Abstraction: LibraryItem serves as an abstract base class holding shared attributes (id, title, year) and declaring the abstract getDetails() method so subclasses define their own formatted output.

- Inheritance: Book and Magazine extend LibraryItem to inherit common fields and methods while adding specific properties like author, genre, or issue number.

- Interfaces: Borrowable defines a borrowing contract (borrow, returnItem, isBorrowed, getName) that borrowable items implement consistently.

- Polymorphism: Library stores mixed items in an ArrayList<LibraryItem>, allowing MainFrame to invoke getDetails() polymorphically and check Borrowable behavior at runtime.

- Encapsulation: Fields in the model and service classes are kept private and accessed or modified through getters, setters, and service methods with validation.
