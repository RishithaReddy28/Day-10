package com.codegnan.fundamentals;

import java.util.Scanner;

public class SumOfDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter transaction ID");
		int tid=sc.nextInt();
		int sum=0;
		while(tid!=0) {
			sum+=tid%10;
			tid/=10;
		}
		System.out.println(sum);
		sc.close();
	}
}
