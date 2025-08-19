package JavaClassDObject.Level1;

class Item {
    int itemCode;
    String itemName;
    double price;

    // Constructor
    Item(int itemCode, String itemName, double price) {
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.price = price;
    }

    // Method to display item and calculate total cost
    void displayItem(int quantity) {
        double totalCost = quantity * price;
        System.out.println("Item Code : " + itemCode);
        System.out.println("Item Name : " + itemName);
        System.out.println("Unit Price: ₹" + price);
        System.out.println("Quantity  : " + quantity);
        System.out.println("Total Cost: ₹" + totalCost);
    }

    public static void main(String[] args) {
        Item item = new Item(1001, "Notebook", 50);
        item.displayItem(10);
    }
}
