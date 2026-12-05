package record;
import java.util.Scanner;

public class main1 {
	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter N: ");
	        int n = sc.nextInt();

	        if (n < 0) {
	            System.out.println("Invalid input: N cannot be negative.");
	        } else {
	            int sum = 0;

	            for (int i = 1; i <= n; i++) {
	                sum = sum + i;
	            }

	            System.out.println("Sum from 1 to " + n + " is: " + sum);
	        }
	        System.out.print("==========================\n");
	        System.out.print("NAME:VARSHA.S.S\n");
	        System.out.print("REG.NO:2117250020494\n");
	        System.out.print("==========================\n");
	        
	    }
	}

