package com.codegnan.control;

import java.util.Scanner;

public class Atm {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Double Avlbalance=50000.0;
		System.out.println("enter the withdrawAmount: ");
		double WA=sc.nextDouble();
		if(WA<=Avlbalance && WA%100==0) {
			Avlbalance-=WA;
			System.out.println("withdrawn"+WA+"succesfully");
			System.out.println("Available balance is:"+Avlbalance);
			
		}
		else {
			System.out.println("Insufficient/incorrect balance");
		}
		sc.close();

	}

}
