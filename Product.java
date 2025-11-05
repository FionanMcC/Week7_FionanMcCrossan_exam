import java.util.ArrayList;
import java.util.Scanner;

public class Product {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> product = new ArrayList<>();

        System.out.print("Name of product: \n");
        String productId = sc.nextLine();
        for (Product s : product) {

                System.out.print("productId already used");
                sc.nextLine().toLowerCase();
                System.out.print("Enter New product Id");
                productId = sc.nextLine();

                System.out.print("Product Not Found");

                public String toString () {
                return "Name" + name;
            }
                public String toString () {
                return "productId" + productId;
            }
                public double toDouble () {
                return "price" + price;
            }
                public int toInt () {
                return "quantity" + quantity;
            }

            }

        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter price:");
        String price = sc.nextLine();

        System.out.print("Enter price:");
        String quantity = sc.nextLine();
    }
}