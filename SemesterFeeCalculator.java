import java.util.Scanner;

public class SemesterFeeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double baseFee, additionalFees;
        int credits;
        int studentType;
        boolean earlyPayment = false, sibling = false;

        double discountPercentage = 0;
        double studentDiscount, discountedBaseFee;
        double creditFee, subtotal;
        double earlyDiscount = 0, siblingDiscount = 0;
        double finalFee;

        System.out.print("Enter Base Fee: ");
        baseFee = sc.nextDouble();

        System.out.print("Enter Number of Credits: ");
        credits = sc.nextInt();

        System.out.print("Enter Additional Fees: ");
        additionalFees = sc.nextDouble();

        System.out.println("\nSelect Student Type:");
        System.out.println("1. Regular");
        System.out.println("2. Honors (5% Discount)");
        System.out.println("3. Scholarship (20% Discount)");
        System.out.println("4. Athlete (10% Discount)");
        studentType = sc.nextInt();

        // Input for early payment
        System.out.print("Early Payment? (y/n): ");
        char ep = sc.next().toLowerCase().charAt(0);
        if(ep == 'y') earlyPayment = true;

        // Input for sibling discount
        System.out.print("Sibling Discount? (y/n): ");
        char sib = sc.next().toLowerCase().charAt(0);
        if(sib == 'y') sibling = true;

        // Student Type Discount
        switch(studentType) {
            case 1:
                discountPercentage = 0; break;
            case 2:
                discountPercentage = 5; break;
            case 3:
                discountPercentage = 20; break;
            case 4:
                discountPercentage = 10; break;
            default:
                System.out.println("Invalid student type selected. Using Regular.");
                discountPercentage = 0;
        }

        studentDiscount = baseFee * discountPercentage / 100;
        discountedBaseFee = baseFee - studentDiscount;

        // Credit-based fee calculation
        creditFee = (discountedBaseFee / 15) * credits;

        subtotal = creditFee + additionalFees;

        // Apply early payment & sibling discount
        if(earlyPayment) earlyDiscount = subtotal * 0.05;
        if(sibling) siblingDiscount = subtotal * 0.03;

        finalFee = subtotal - (earlyDiscount + siblingDiscount);

        // Display result
        System.out.println("\n----- Fee Breakdown -----");
        System.out.printf("Student Discount: ₹%.2f%n", studentDiscount);
        System.out.printf("Credit Fee: ₹%.2f%n", creditFee);
        System.out.printf("Subtotal: ₹%.2f%n", subtotal);
        System.out.printf("Early Payment Discount: ₹%.2f%n", earlyDiscount);
        System.out.printf("Sibling Discount: ₹%.2f%n", siblingDiscount);
        System.out.printf("Final Semester Fee: ₹%.2f%n", finalFee);

        sc.close();
    }
}