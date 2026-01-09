package com.vendingMachine;

import java.util.Scanner;

public class DriverClass {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		VendingMachine vm = new VendingMachine();

		System.out.println("=====> 🤩 WELCOME TO MAGIC VENDING MACHINE 🤩 <=====");

		System.out.println("Enter Coins To Insert:");
		int coins = sc.nextInt();

		vm.insertCoins(coins);

		System.out.println("\nEnter Item Name : ");
		String name = sc.next();

		System.out.println("Enter Item Price : ");
		int price = sc.nextInt();

		System.out.println("Enter Item code : ");
		String code = sc.next();

		Item i1 = new Item(name, price, code);

		vm.buyItem(i1);

		sc.close();

		/*
		 * Item i1 = new Item("Chips", 30, "121"); Item i2 = new Item("Chacolate", 50,
		 * "A13");
		 * 
		 * VendingMachine vm = new VendingMachine();
		 * 
		 * vm.insertCoins(40);
		 * 
		 * vm.buyItem(i1); vm.buyItem(i2);
		 */
	}
}
