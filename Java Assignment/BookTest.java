
import java.util.*;

class Book {
    private String name, author, publisher;
    private int ISBN_number;

    public Book(String n, int i, String a, String p) {
        setName(n);
        setISBN(i);
        setAuthor(a);   
        setPublisher(p);
    }

    public void setName(String n) {
        this.name = n;
    }

    public void setAuthor(String a) {
        this.author = a;
    }

    public void setPublisher(String p) {
        this.publisher = p;
    }

    public void setISBN(int I) {
        this.ISBN_number = I;
    }

    String getName() {
        return name;
    }

    String getAuthor() {
        return author;
    }

    String getPublisher() {
        return publisher;
    }

    int getISBN() {
        return ISBN_number;
    }

    String getBookInfo() {
        String info = "Name: " + getName() + "\nISBN Number: " + getISBN() + "\nAuthor: " + getAuthor() +"\nPublisher: "+ getPublisher();
        return info;
    }
}


public class BookTest {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Book[] book = new Book[30];
        System.out.println("Enter all books data: ");
        for (int i = 1; i <= 30; i++) {
            System.out.println("Book number "+ i);
            String name,author,publisher;
            int ISBN_number;
            System.out.print("Enter the book name: ");
            name = s.nextLine();
            System.out.print("Enter the book ISBN Number: ");
            ISBN_number = s.nextInt();
            System.out.print("Enter the book Author: ");
            author = s.nextLine();
            System.out.print("Enter the book Publisher: ");
            publisher = s.nextLine();
            book[i] = new Book(name, ISBN_number, author, publisher);
        }
        for (int i = 1; i <= 30; i++) {
            System.out.println("\n\nBook "+i );
            System.out.print(book[i].getBookInfo());
        }
        s.close(); 
    }
}
