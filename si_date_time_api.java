import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input start date
        System.out.print("Enter start date (YYYY-MM-DD): ");
        String inputDate = sc.nextLine();
        LocalDate startDate = LocalDate.parse(inputDate);

        // Input initial amount
        System.out.print("Enter initial amount: ");
        double principal = sc.nextDouble();

        double rate = 0.08; // 8% per annum
        LocalDate currentDate = LocalDate.now();

        // Days between
        long days = ChronoUnit.DAYS.between(startDate, currentDate);
        double interest = (principal * rate * days) / 365;
        double totalAmount = principal + interest;

        System.out.println("Number of days: " + days);
        System.out.println("Interest earned: " + String.format("%.2f", interest));
        System.out.println("Total amount: " + String.format("%.2f", totalAmount));
    }
}
