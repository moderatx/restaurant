# Restaurant Management System

## Overview

Our RMS is a Java console app for small restaurant or cafe . It helps you to manage menu , inforamtion inside , add , edit and delete , managa your customers and grow your CRM , take orders , manage all payments, and give you a basic sales report .  The project  itslef is made  with simple object-oriented Java, Maven, and CSV file storage.

The application is easy adn small enough to run, open and see . It does not use a DB, GUI framework or web framework.

## Features

- Add food and drink menu items
Change anytime , add anything , From foods to drinks , give a price tag , use your customer id for a CRM 
- View and browse menu data
Browse menu items , find exact product by name or ID
- Register and view customers
Register customers by ID and keep them in database , as i said early for a CRM and it can be used for the further news and announcements , Also loyalty programs availabe , which i will show you later 
- Create new orders
Anytime when some new position opens and there is a new products , you can add it in the system with its name , tag and price
- Add menu items to orders
Once the products are in the database , when new order pops up you can already have the product in your system 
- View order details
Summary of the order, overall price and items in the cart 
- Complete payments using cash or card
Didnt integrate paypal sandbox , but when the customer wants to pay, he can pay cash or redirect it to the card machine 
- Update customer loyalty points after payment
As if earlier i mentioned about Customer IDs , when customer gets order ready and pays , his loyalty points automatically get added to the system 
- View all order summaries
Overall view
- View a sales report(not so much data)
All data in your hands 
- Save and load menu and customer info using CSV files

## OOP Concepts Used

### Encapsulation

The model classes use private fields with public getters and setters. For example, MenuItem, Customer, and Order secur their info data  and validate important values such as names, prices, and quantities.

### Inheritance

MenuItem is the parent class for menu records. FoodItem and DrinkItem extend it because both share fields such as ID, name, price, category, and availability, but each one has also has its own details.

### Polymorphism

The menu is stored as a List<MenuItem>, but the actual items can be FoodItem or DrinkItem. When the app shows the menu, it calls getDisplayDetails(), and the correct food or drink version is used here

### Abstraction

MenuItem is an abstract class. It contains shared menu item behavior and requires child classes to implement getDisplayDetails().

## Project Structure
restaurant-management-system/
├── README.md
├── pom.xml
├── data/
│   ├── menu.csv
│   ├── customers.csv
│   └── orders.csv
├── docs/
│   ├── manual-testing-checklist.md
│   ├── report-notes.md
│   └── video-demo-script.md
└── src/
    └── main/
        └── java/
            └── com/
                └── student/
                    └── restaurant/
                        ├── Main.java
                        ├── app/
                        │   └── RestaurantApp.java
                        ├── model/
                        │   ├── Customer.java
                        │   ├── DrinkItem.java
                        │   ├── FoodItem.java
                        │   ├── MenuItem.java
                        │   ├── Order.java
                        │   ├── OrderItem.java
                        │   ├── OrderStatus.java
                        │   ├── Payment.java
                        │   ├── PaymentMethod.java
                        │   └── RestaurantTable.java
                        ├── service/
                        │   ├── CustomerService.java
                        │   ├── MenuService.java
                        │   ├── OrderService.java
                        │   └── ReportService.java
                        ├── storage/
                        │   └── FileStorageService.java
                        └── util/
                            └── InputHelper.java
## How to Run

Make sure Java 17 or newer and Maven are installed.

Compile the project:

mvn clean compile
Run the application:

mvn exec:java
You can also run it with the explicit main class:

mvn exec:java -Dexec.mainClass="com.student.restaurant.Main"
## Example Usage

1. Add Food Item
Name: Margherita Pizza
Price: 8.5
Category: Main Course
Preparation time in minutes: 15
Vegetarian (yes/no): yes

5. Register Customer
Full name: John Smith
Phone number: +4912345678

7. Create New Order
Customer ID: 1
Table number: 4

8. Add Item To Order
Order ID: 1
Menu item ID: 1
Quantity: 2

10. Complete Payment
Order ID: 1
Payment method (CASH/CARD): CASH
Payment amount: 20
## CSV Storage

An application saves data into the data folder:

- menu.csv stores food and drink menu items
- customers.csv stores customer records
- orders.csv stores order summaries

Customers and menu items are fully loaded back into the application. Orders are saved as summaries because full order reconstruction from CSV would make the project more harder and its more than assignment structure and task

## Limitations

- The application uses a console UI only.
- CSV storage is simple and not suitable for very large data.
- Saved orders are overallrecords and are not fully loaded back into the system.
- There is no login system or staff role management.
- Table arrangement  is represented by a model clas but not fully managed in the menu.

## Future Improvements

- GUI
- Database
A biger database to work with bigger info such older reports and new items , also storage info
- User login
As a big improvement i would add a login page and admin page to add , edit bigger internal info, also for users , they can login and order
- Advanced reporting
Filtered reports by time , place, ID, Itema and etc.
- Table reservation
Whats the main thing for systems like that? Comfort table booking , since our system isnot big, i would have a Table reservation as a further development, Time , people capacity and suggestions for food
- Full order loading from CSV
A bigger limit