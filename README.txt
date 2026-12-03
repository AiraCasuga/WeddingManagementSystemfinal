# Wedding Management System (Java Console Application)

## Requirements
- JDK 8 or later
- NetBeans, IntelliJ, or VS Code (or a terminal)

## Run using a terminal
1. Extract this ZIP file.
2. Open a terminal in the folder containing the `.java` files.
3. Compile:
   `javac *.java`
4. Run:
   `java Main`

The program creates `wedding_data.dat` in the current working directory to save packages, customers, and bookings between runs. Keep this file if you want to retain saved records.

## Manager login
- Username: `group 1`
- Password: `adminadmin`

## Default sample packages
Three sample packages are added automatically only when the package list is empty. They are sample data and can be changed in `PackageManager.java`.

## Main functions
- Add and view wedding packages
- Create a customer record using a reservation questionnaire
- Recommend packages using budget, guest count, and preferred location
- Check availability for the same package/date/time
- View customer and booking information
- Cancel and reschedule bookings
- Save and load records using Java object serialization

## OOP concepts demonstrated
- Encapsulation: private fields and public methods
- Inheritance: `Manager` and `Customer` extend `User`
- Abstraction: `User` is an abstract class
- Polymorphism: `displayRole()` is overridden
- Method overloading: `RecommendationService.recommendPackages()` has two signatures
- Collections: `ArrayList` and `HashMap`
- Exception handling: input parsing and file operations

## Notes / scope
This is a desktop academic prototype. It does not process online payments, send email/SMS notifications, or provide real-time venue calendars. Availability checking prevents two active bookings for the same package at the exact same date and time; it is not a full venue-capacity or time-overlap scheduler.
