package com.carShowroomManagement;

import java.util.Scanner;

public class Showroom implements utility
{
	String showroom_address;
	String showroom_name;
	int total_employees;
	int total_cars_in_stock=0;
	String manager_name;
	
	@Override
	public void get_details()
	{
		System.out.println("Showroom name: "+showroom_name);
		System.out.println("Showroom address: "+showroom_address);
		System.out.println("Manager name: "+manager_name);
		System.out.println("Total employees: "+total_employees);
		System.out.println("Total cars in stock: "+total_cars_in_stock);
			
	}
	
	@Override
	public void set_details()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("------------ ENTER SHOWROOM DETAILS -------------");
		System.out.println();
		System.out.println("SHOWROOM NAME: ");
		showroom_name=sc.nextLine();
		System.out.println("SHOWROOM ADDRESS: ");
		showroom_address=sc.nextLine();
		System.out.println("MANAGER NAME: ");  
		manager_name=sc.nextLine();
		System.out.println("TOTAL NO OF EMPLOYEES: ");
		total_employees=sc.nextInt();
		System.out.println("TOTAL CARS IN STOCK: ");
		total_cars_in_stock=sc.nextInt();
	}
	
}
