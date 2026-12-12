package Homework_problemsets.Problemset_06;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

class Books {
    public int BookId;
    public String BookName, BookAuthor, YearofPub, Status;
    public float Price;

    Books(int id, String name, String author, String year, float price) {
        BookId = id;
        BookName = name;
        BookAuthor = author;
        YearofPub = year;
        Price = price;
        Status = "not added";
    }

    public void AddNewBooks() {
        Status = "available";
    }

    public void DeleteBooks() {
        Status = "deleted";
    }

    public void DisplayBookDetails() {
        System.out.println(BookId + " " + BookName + " " +
                BookAuthor + " " + YearofPub +
                " price: " + Price + " " + Status);
    }

    public void InquiryBook() {
        System.out.println(BookName + " is " + Status);
    }
}

class Publisher {
    public int Id, PhoneNo;
    public String Name, Address;

    boolean active;
    String order = "no order";

    Publisher(int id, String name, String address, int phone) {
        Id = id;
        Name = name;
        Address = address;
        PhoneNo = phone;
    }

    public void AddPub() {
        active = true;
    }

    public void ModifyPub(String address) {
        Address = address;
    }

    public void DeletePub() {
        active = false;
    }

    public void OrderStatus() {
        System.out.println("order : " + order);
    }
}

class User {
    public int UserID, PhoneNo;
    public String UserName, UserAddress;

    boolean active;
    Books borrowed;
    LocalDate due;

    User(int id, String name, String address, int phone) {
        UserID = id;
        UserName = name;
        UserAddress = address;
        PhoneNo = phone;
    }

    public void ReturnBooks() {
        if (borrowed != null) {
            borrowed.Status = "available";
            borrowed = null;
            due = null;
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("No book to return.");
        }
    }

    public int PayFine(LocalDate Dt) {
        if (due == null) {
            return 0;
        }

        return (int) Math.max(0, ChronoUnit.DAYS.between(due, Dt)) * 5;
    }

    public void AddNewUser() {
        active = true;
    }

    public void DeleteUser() {
        active = false;
    }

    public void UpdateDetails(String address) {
        UserAddress = address;
    }

    public void BookPurchase(Books b) {
        if (active && b != null && b.Status.equals("available")) {
            b.Status = "sold";
            System.out.println("Book purchased successfully.");
        } else {
            System.out.println("Book not available for purchase.");
        }
    }

    public void BorrowBooks(Books b, LocalDate date) {
        if (active && borrowed == null && b != null
                && b.Status.equals("available")) {

            borrowed = b;
            due = date;
            b.Status = "borrowed";

            System.out.println("Book borrowed successfully.");
        } else {
            System.out.println("Book cannot be borrowed.");
        }
    }
}

class Librarian {
    public int Id;
    public String Name;

    Books book;
    User user;
    Publisher pub;

    Librarian(int id, String name, Books b, User u, Publisher p) {
        Id = id;
        Name = name;
        book = b;
        user = u;
        pub = p;
    }

    public void SearchBook(String name) {
        if (book != null &&
                book.BookName.equalsIgnoreCase(name) &&
                !book.Status.equals("deleted")) {

            book.DisplayBookDetails();

        } else {
            System.out.println("book not found");
        }
    }

    public boolean VerifyMember(int id) {
        return user != null && user.UserID == id && user.active;
    }

    public void OrderBooks() {
        if (pub != null && pub.active) {
            pub.order = "ordered";
        }
    }

    public void SellBooks() {
        if (user != null) {
            user.BookPurchase(book);
        }
    }
}

public class Library {

    public static void main(String[] args) {

        Books b = new Books(1, "Java basics", "Sam", "2025", 450);

        User u = new User(101, "Rahim", "Dhaka", 12345);

        Publisher p = new Publisher(2, "ABC books", "Dhaka", 67890);

        Librarian l = new Librarian(3, "Karim", b, u, p);

        b.AddNewBooks();
        u.AddNewUser();
        p.AddPub();

        l.SearchBook("Java basics");

        System.out.println("member verified: " + l.VerifyMember(101));

        l.OrderBooks();
        p.OrderStatus();

        u.BorrowBooks(b, LocalDate.of(2026, 12, 1));

        b.InquiryBook();

        System.out.println("fine: " +
                u.PayFine(LocalDate.of(2026, 12, 3)));

        u.ReturnBooks();

        l.SellBooks();

        b.InquiryBook();
    }
}