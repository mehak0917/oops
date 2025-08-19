package JavaClassDObject.Level2;

class CartItem {
    String itemName;
    double price;
    int quantity;

    // Constructor
    CartItem(String itemName, double price, int quantity) {
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    // Add quantity
    void addQuantity(int q) {
        quantity += q;
        System.out.println(q + " " + itemName + "(s) added to cart.");
    }

    // Remove quantity
    void removeQuantity(int q) {
        if (q <= quantity) {
            quantity -= q;
            System.out.println(q + " " + itemName + "(s) removed from cart.");
        } else {
            System.out.println("Cannot remove more than current quantity.");
        }
    }

    // Display total cost
    void displayTotal() {
        double total = price * quantity;
        System.out.println("Item Name : " + itemName);
        System.out.println("Unit Price: ₹" + price);
        System.out.println("Quantity  : " + quantity);
        System.out.println("Total Cost: ₹" + total);
    }

    public static void main(String[] args) {
        CartItem cart = new CartItem("Pen", 10.0, 2);
        cart.addQuantity(3);
        cart.removeQuantity(1);
        cart.displayTotal();
    }
}

