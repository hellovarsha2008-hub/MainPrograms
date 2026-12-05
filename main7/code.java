package record;


import java.util.Scanner;

class main6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter dividend: ");
            String x = sc.next();

            System.out.print("Enter divisor: ");
            String y = sc.next();

            int a, b;

            try {
                a = Integer.parseInt(x);
                b = Integer.parseInt(y);
            } catch (NumberFormatException e) {
                System.out.println("Invalid Input");
                return;
            }

            if (b == 0) {
                System.out.println("Cannot divide by zero");
                return;
            }

            int result = a / b;
            System.out.println("Quotient = " + result);

        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        } finally {
            System.out.println("Program execution completed.");
            sc.close();

            System.out.println("==========================");
            System.out.println("NAME:VARSHA.S.S");
            System.out.println("REG.NO:2117250020494");
            System.out.println("==========================");
        }
    }
}


