import java.util.Scanner;

public class SmartRetailCheckout {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Smart Retail Checkout ===");

        // 1: Prompt for category (G/E/C/H)
        System.out.print("Enter category (G=Grocery, E=Electronics, C=Clothing, H=Household): ");
        char category = input.next().toUpperCase().charAt(0);

        // 2: Prompt for quantity
        int qty;
        do {
            System.out.print("Enter quantity (>0): ");
            qty = input.nextInt();
            if (qty <= 0) System.out.println("Quantity must be greater than 0!");
        } while (qty <= 0);

        // 3: Prompt for unit price
        double price;
        do {
            System.out.print("Enter unit price (>0): $");
            price = input.nextDouble();
            if (price <= 0) System.out.println("Price must be greater than $0!");
        } while (price <= 0);

        // 4: Member status
        System.out.print("Is customer a member? (Y/N): ");
        boolean isMember = input.next().equalsIgnoreCase("Y");

        // 5: Clearance status
        System.out.print("Is item clearance? (Y/N): ");
        boolean isClearance = input.next().equalsIgnoreCase("Y");

        // 6: Coupon code
        System.out.print("Enter coupon code (or press Enter): ");
        input.nextLine(); // consume newline
        String coupon = input.nextLine();

        // Subtotal
        double subtotal = qty * price;

        // 7: Base discount tiers
        double baseDiscountRate;
        if (qty >= 20) {
            baseDiscountRate = 0.12;
        } else if (qty >= 10) {
            baseDiscountRate = 0.07;
        } else if (qty >= 5) {
            baseDiscountRate = 0.03;
        } else {
            baseDiscountRate = 0.0;
        }

        // 8: Member bonus
        double discountRate = baseDiscountRate;
        if (isMember && subtotal >= 200) {
            discountRate += 0.05;
        }

        // 9: Apply discount
        double discountedSubtotal = subtotal * (1 - discountRate);

        // 10: Coupon rule
        if (coupon.equalsIgnoreCase("SAVE10") && !isClearance) {
            discountedSubtotal = Math.max(0, discountedSubtotal - 10);
        }

        // 11: Tax rate using switch
        double taxRate;
        switch (category) {
            case 'G': taxRate = 0.0; break;
            case 'E': taxRate = 0.08; break;
            case 'C': taxRate = 0.06; break;
            case 'H': taxRate = 0.05; break;
            default: taxRate = 0.07; break;
        }

        double tax = discountedSubtotal * taxRate;
        double finalTotal = discountedSubtotal + tax;

        // 12: Risk flag
        boolean highRisk = (subtotal > 1000 && !isMember) || (qty > 50) || (price > 500 && category == 'E');

        // 13: Conditional operator for risk label
        String riskLabel = highRisk ? "HIGH_RISK" : "NORMAL";

        // Receipt
        System.out.println("\n--- Receipt ---");
        System.out.printf("Category: %c%n", category);
        System.out.printf("Qty: %d%n", qty);
        System.out.printf("Unit Price: $%.2f%n", price);
        System.out.printf("Subtotal: $%.2f%n", subtotal);
        System.out.printf("Discount Rate: %.0f%%%n", discountRate * 100);
        System.out.printf("After Discounts: $%.2f%n", discountedSubtotal);
        System.out.printf("Tax Rate: %.0f%%%n", taxRate * 100);
        System.out.printf("Tax: $%.2f%n", tax);
        System.out.printf("Final Total: $%.2f%n", finalTotal);
        System.out.println("Risk Flag: " + riskLabel);

        input.close();
    }
}