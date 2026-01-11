import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the length of first parallel side: ");
        double a = sc.nextDouble();
        
        System.out.print("Enter the length of second parallel side: ");
        double b = sc.nextDouble();
        
        System.out.print("Enter the height: ");
        double h = sc.nextDouble();
        
        double area = h * (a + b) / 2;
        
        System.out.println("Area of trapezoid: " + area);
        
        sc.close();
    }
}
