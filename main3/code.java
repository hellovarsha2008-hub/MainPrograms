package record;

import java.util.Scanner;

//NAME: VARSHA S.S
//REG NO: 2117250020494

public class main3 {

    static int fibonacci(int n) {

        if (n == 0)
            return 0;
        else if (n == 1)
            return 1;
        else
            return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {

        Scanner obj = new Scanner(System.in);

        int type = obj.nextInt();
        int n = obj.nextInt();

        if (n <= 0) {
            System.out.print("Invalid Input");
        }
        else if (type == 1) {

            for (int i = 0; i < n; i++) {
                System.out.print(fibonacci(i));
                System.out.print(" ");
            }

        }
        else if (type == 2) {

            System.out.print("Fibonacci value = " + fibonacci(n));
        }

        System.out.println("\n===================");
        System.out.println("NAME: VARSHA S.S");
        System.out.println("REG.NO: 2117250020494");
        System.out.println("======================");
    }
}

	       
