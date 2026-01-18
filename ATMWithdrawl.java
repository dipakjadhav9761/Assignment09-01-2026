package problemsIfElse;

import java.util.Scanner;

public class ATMWithdrawl {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int balance = sc.nextInt();
	        int amount = sc.nextInt();

	        if (amount % 100 != 0)
	            System.out.println("INVALID AMOUNT");
	        else if (balance < amount)
	            System.out.println("INSUFFICIENT BALANCE");
	        else
	            System.out.println("WITHDRAWAL SUCCESSFUL");
	    }
	}


