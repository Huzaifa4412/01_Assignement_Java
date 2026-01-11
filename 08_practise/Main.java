import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the length of first side: ");
        double a = sc.nextDouble();
        
        System.out.print("Enter the length of second side: ");
        double b = sc.nextDouble();
        
        System.out.print("Enter the length of third side: ");
        double c = sc.nextDouble();
        
        double s = (a + b + c) / 2;
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
        
        System.out.println("Area of triangle: " + area);
        
        sc.close();
    }
}
