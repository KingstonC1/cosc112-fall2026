import java.util.Scanner;

public class Myorder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Menu");
        System.out.println("1. Pizza");
        System.out.println("2. Sandwich");
        System.out.println("3. Hamburger");

        System.out.println("Please enter your order (1-3):  ");
        
        
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number between 1 and 3.");
            scanner.close();
            return;
        }
        
        int nInput = scanner.nextInt();
        
      
        if (nInput < 1 || nInput > 3) {
            System.out.println("Invalid menu option. Please enter a number between 1 and 3.");
            scanner.close();
            return;
        }
        
        double nPrice = 0;
        
        if (nInput == 1) {
            nPrice = 2.50;
            System.out.println("You choose the pizza. Thank you for your order. Total cost:  $" + nPrice);
        } else if (nInput == 2) {
            nPrice = 3;
            System.out.println("You choose the sandwich. Thank you for your order. Total cost:  $" + nPrice);
        } else if (nInput == 3) {
            nPrice = 3.50;
            System.out.println("You choose the hamburger. Thank you for your order. Total cost:  $" + nPrice);
        }

        scanner.close();
    }
}
