# Backbencher Travellers (Java GUI Project)

This is a simple desktop travel app made with **Java Swing**. Users can log in, look at travel places, check tour packages, and manage travel bookings.

## What This App Can Do

* **Login and Register (`UserLoginSystem.java`):** New users can create an account. Returning users can log in. Admin login opens the booking system, and normal user login opens the travel page.
* **Explore Places (`start.java`):** Users can click on destination buttons or type a place name (like USA, France, Italy, or Thailand) to see travel packages and prices.
* **Booking and Billing (`TravelManagementSystem.java`):** Users can enter personal details, pick travel and flight choices, calculate total cost, see a receipt, and convert money between currencies.
* **Pictures:** The project uses image files for icons, place cards, backgrounds, and messages.

## How to Run the Project

1. Put all `.java` files and all picture files in the **same folder**.
2. Open your terminal or command prompt in that folder.
3. Compile the Java files:
   ```bash
   javac *.java
   java UserLoginSystem
   
