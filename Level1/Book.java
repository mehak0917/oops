package JavaClassDObject.Level1;

class Book {
    String title;
    String author;
    double price;

    // Constructor
    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Method to display book details
    void displayBook() {
        System.out.println("Title : " + title);
        System.out.println("Author: " + author);
        System.out.println("Price : ₹" + price);
    }

    public static void main(String[] args) {
        Book book = new Book("The Alchemist", "Paulo Coelho", 350.50);
        book.displayBook();
    }
}

