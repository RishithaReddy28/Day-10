package com.codegnan.fundamentals;

import java.util.Scanner;

public class MobilePin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int count=0;
		int temp=n;
		if (n==0)
			count=1;
		else
			while(temp!=0) {
				temp/=10;
				count++;
			}
		System.out.println(count);
		sc.close();
	}
}
