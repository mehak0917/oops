package JavaClassDObject.Level2;

class MovieTicket {
    String movieName;
    int seatNumber;
    double price;

    // Book a ticket
    void bookTicket(String movieName, int seatNumber, double price) {
        this.movieName = movieName;
        this.seatNumber = seatNumber;
        this.price = price;
        System.out.println("Ticket Booked Successfully!");
    }

    // Display ticket details
    void displayTicket() {
        System.out.println("Movie Name : " + movieName);
        System.out.println("Seat Number: " + seatNumber);
        System.out.println("Price      : ₹" + price);
    }

    public static void main(String[] args) {
        MovieTicket ticket = new MovieTicket();
        ticket.bookTicket("Avengers: Endgame", 45, 250.0);
        ticket.displayTicket();
    }
}

