import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // Print header instructions
        System.out.println("-----------------------------------------------------------------");
        System.out.println("| Note: do not use any symbols when inputting data! (no $ or %) |");
        System.out.println("-----------------------------------------------------------------");

        System.out.print("Enter your Bill($): ");                     // asks for bill
        double initialBill = scan.nextDouble();                       // stores user input as a double

        System.out.print("Tip Percent (whole number): ");             // asks for tip %
        int tipPercent = scan.nextInt();                              // stores user input as an int

        System.out.print("Number of People: ");                       // asks for number of people
        int numberOfPeople = scan.nextInt();                          // stores user input as an int

        double tipPercentDecimal = tipPercent / 100.0;                // convert whole number to decimal percent
        double tip = initialBill * tipPercentDecimal;                 // calculate tip
        double totalBill = initialBill + tip;                         // calculates total bill with tip
        double tipPerPerson = tip / numberOfPeople;                   // calculates tip per person
        double totalBillPerPerson = totalBill / numberOfPeople;       // calculates total bill per person

        // displays results rounded to 2 decimal places
        System.out.println();
        System.out.printf("| Tip: $%.2f %n", tip);
        System.out.printf("| Total bill: $%.2f %n", totalBill);
        System.out.printf("| Tip per person: $%.2f %n", tipPerPerson);
        System.out.printf("| Total bill per person: $%.2f %n", totalBillPerPerson);

        scan.close();
    }
}