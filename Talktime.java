package com.codegnan.control;

import java.util.Scanner;

public class Talktime {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the minutes used: ");
		double min=sc.nextDouble();
		if(min<100) {
			System.out.println("your plan is Basic");
		}else if(min>100 && min<300 ){
			System.out.println("your plan is standard");
		}else if(min>300 &&min<500 ){
			System.out.println("your plan is premium");
		}else {
			System.out.println("your plan is unlimited");
		}

	}

}
