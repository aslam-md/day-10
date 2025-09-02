package com.codegnan.control;

import java.util.Scanner;

public class Twotable {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the table number: ");
		int num=sc.nextInt();
		for(int i=1;i<=20;i++) {
			int val=num*i;
			System.out.println(num+"*"+i+" : "+val);
		}
		sc.close();

	}

}
