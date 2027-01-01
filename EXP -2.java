class Book {
    String title;
    int pages;

    Book(String title, int pages) {
        this.title = title;
        this.pages = pages;
    }
}

class Student {
    String name;
    Book favoriteBook; // Reference to another object

    Student(String name, Book favoriteBook) {
        this.name = name;
        this.favoriteBook = favoriteBook;
    }
}

public class obj{
    public static void main(String[] args) {
        int id = 101;
        Book b1 = new Book("Clean Code", 464);
        Student s1 = new Student("Aarav", b1);
        
        System.out.println("Before update: " + s1.favoriteBook.pages);
        updatePages(b1, 500);
        System.out.println("After update: " + s1.favoriteBook.pages);
    }

    public static void updatePages(Book bookRef, int newPages) {
        bookRef.pages = newPages;
    }
}
