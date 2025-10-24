package com.codegnan.fundamentals;

import java.util.Scanner;

public class AmstrongNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();
	        int originalNum = num;
	        int sum = 0;
	        while (num != 0) {
	            int digit = num % 10;
	            sum += digit * digit * digit; // cube of the digit
	            num /= 10;
	        }
	        if (sum == originalNum)
	            System.out.println("Armstrong Number");
	        else
	            System.out.println("Not Armstrong");
	        sc.close();
	}
}
