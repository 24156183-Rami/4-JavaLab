import java.util.Scanner;

class Toy {
    int toyId;
    String toyName;
    int quantity;
    double price;

    void input(Scanner sc) {
        System.out.print("Enter Toy ID: ");
        toyId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Toy Name: ");
        toyName = sc.nextLine();

        System.out.print("Enter Toy Quantity: ");
        quantity = sc.nextInt();

        System.out.print("Enter Toy Price: ");
        price = sc.nextDouble();
    }

    double getAmount() {
        return quantity * price;
    }

    void display() {
        System.out.println("Toy ID: " + toyId);
        System.out.println("Toy Name: " + toyName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: " + price);
        System.out.println("Amount: " + getAmount());
        System.out.println("------------------------");
    }
}

class ToyBilling {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of toys: ");
        int n = sc.nextInt();

        Toy[] toys = new Toy[n];
        double totalBill = 0;

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Toy " + (i + 1));
            toys[i] = new Toy();
            toys[i].input(sc);
            totalBill += toys[i].getAmount();
        }

        System.out.println("\n--- Toy Details ---");
        for (int i = 0; i < n; i++) {
            toys[i].display();
        }

        System.out.println("Total Billing Amount = " + totalBill);
    }
}
