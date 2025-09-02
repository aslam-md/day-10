package com.codegnan.control;
import java.util.Scanner;


public class Greetcitypeople {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the city name:");
		String city=sc.next();
		if(city.equalsIgnoreCase("hyderabad")) {
			System.out.println("Helloo hyderabadi ...Adab");
		}else if(city.equalsIgnoreCase("bangalore")) {
			System.out.println("helloo  kannadiga ..namaskara");
		}else if(city.equalsIgnoreCase("chennai")) {
			System.out.println("helloo madarasi...vanakkam");
			
		}else {
			System.out.println("invalid city");
		}
		sc.close();
	}

}
