package record;

import java.util.Scanner;

public class main2 {
	
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            String input = sc.nextLine();

            String[] value = input.split(" ");

            if (value.length == 1) {

                
                boolean prime = true;

                if (n <= 1) {
                    prime = false;
                } else {
                    for (int i = 2; i <= n / 2; i++) {
                        if (n % i == 0) {
                            prime = false;
                            break;
                        }
                    }
                }

                if (prime) {
                    System.out.println(n + " is Prime");
                } else {
                    System.out.println(n + " is Not Prime");
                }

            } else if (value.length == 2) {

                int start = Integer.parseInt(value[0]);
                int end = Integer.parseInt(value[1]);

                System.out.print("Prime numbers between " + start + " and " + end + ": ");

                for (int n = start; n <= end; n++) {

                    boolean prime = true;

                    if (n <= 1) {
                        prime = false;
                    } else {
                        for (int i = 2; i <= n / 2; i++) {
                            if (n % i == 0) {
                                prime = false;
                                break;
                            }
                        }
                    }

                    if (prime) {
                        System.out.print(n + " ");
                    }
                }

                System.out.println();

            } else {
                System.out.println("Invalid input!");
            }

        } catch (Exception e) {
            System.out.println("Invalid input! Please enter a valid integer.");
        }

        System.out.println("==========================");
        System.out.println("NAME:VARSHA.S.S");
        System.out.println("REG.NO:2117250020494");
        System.out.println("==========================");
    }
}



        
        

        

