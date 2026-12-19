# Hotel Management System

This is a desktop app I made to manage a small hotel: rooms, guest bookings, and billing when a guest checks out. I made it as my BCA project and to get comfortable with Java and MySQL working together.



## What it can do
- Login for the admin
- Show all rooms, and add new ones
- Book a room for a guest (it checks the name, a 10-digit phone number, and the dates)
- Show all bookings with the guest name, room, dates, status and bill
- Check a guest out, which works out the bill (number of nights x room price) and makes the room free again
- [Your own feature, once you build it]

## Built with
Java, Swing, JDBC, MySQL, VS Code, Git

## How the code is organised
I split it into layers so each part has one job:
- `model` holds the data classes (Room, Guest, Booking)
- `dao` is the only place where SQL is written
- `db` has the database connection
- `ui` has all the screens
- `sql/schema.sql` creates the database and some sample rooms

## Running it on your computer
1. Install a JDK, MySQL Server and MySQL Workbench.
2. Open `sql/schema.sql` in Workbench and run it.
3. Copy `config.example.properties`, rename the copy to `config.properties`, and put your own MySQL password in it.
4. Make sure the jar in the `lib` folder is added to the project's referenced libraries.
5. Run `App.java` and log in with `admin` / `admin123`.

## Things I found tricky
- [Write 1-2 real problems you ran into. For