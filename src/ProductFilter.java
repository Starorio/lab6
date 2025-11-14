import java.util.*;
import java.util.stream.*;

class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class ProductFilter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product("Shirt", 45.50));
        products.add(new Product("Bag", 120.00));
        products.add(new Product("Shoes", 80.25));
        products.add(new Product("Cap", 25.00));

        System.out.print("Enter price limit: ");
        double limit = sc.nextDouble();

        long count = products.stream()
                .filter(p -> p.price > limit)
                .count();

        System.out.println("Number of products above " + limit + " = " + count);
    }
}
