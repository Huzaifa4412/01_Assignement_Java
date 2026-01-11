import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the voltage: ");
        double voltage = sc.nextDouble();
        
        System.out.print("Enter the amperes: ");
        double amperes = sc.nextDouble();
        
        double watts = voltage * amperes;
        
        System.out.println("Watts: " + watts);
        
        sc.close();
    }
}
