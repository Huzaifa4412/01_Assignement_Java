import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the original selling price: ");
        double originalPrice = scanner.nextDouble();
        
        System.out.print("Enter the discount percentage: ");
        double discountPercentage = scanner.nextDouble();
        
        double discount = originalPrice * (discountPercentage / 100.0);
        double discountedPrice = originalPrice - discount;
        
        System.out.println("Discounted selling price: " + discountedPrice);
        
        scanner.close();
    }
}