import java.util.Scanner;

public class LibraryFine {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Book ID: ");
        String bookID = scanner.nextLine();

        System.out.print("Enter Days Overdue: ");
        int daysOverdue = scanner.nextInt();

        if (daysOverdue <= 0) {
            System.out.println("No fine. Book returned on time.");
            return;
        }

        int fineRate;
        if (daysOverdue <= 7) {
            fineRate = 20;
        } else if (daysOverdue <= 14) {
            fineRate = 50;
        } else {
            fineRate = 100;
        }

        int fineAmount = daysOverdue * fineRate;

        System.out.println("\nBook ID: " + bookID);
        System.out.println("Days Overdue: " + daysOverdue);
        System.out.println("Fine Rate: Ksh. " + fineRate);
        System.out.println("Fine Amount: Ksh. " + fineAmount);

        scanner.close();
    }
}