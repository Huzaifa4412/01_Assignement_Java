
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the obtained marks: ");
        double obtainedMarks = sc.nextDouble();
        System.out.print("Enter the maximum marks: ");
        double maximumMarks = sc.nextDouble();

        double percentage = (obtainedMarks / maximumMarks) * 100;

        System.out.printf("Percentage Marks: %.2f%%\n", percentage);
    }
}
