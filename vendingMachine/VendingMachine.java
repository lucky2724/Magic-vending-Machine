package com.vendingMachine;

public class VendingMachine {
	int coins = 0;

	public void insertCoins(int c) {
		coins += c;
		System.out.println("Coins inserted : ₹" + c);
		System.out.println("Total Coins    : ₹" + coins);
	}

	void buyItem(Item i) {
		System.out.println("\nSelected Item : " + i.name);

		if (i.isFree()) {
			System.out.println("Magic Code !! Item is Free..!!");
			System.out.println("Enjoy Your " + i.name +" 🥳🥳🥳");
			return;
		}

		if (coins >= i.price) {
			coins -= i.price;
			System.out.println("Item Purchased Sucessfully!!!");
			System.out.println("Item Price  : ₹" + i.price);
			System.out.println("Remaining Balance : ₹" + coins);
		} else {
			System.out.println("Insufficient Balance !!");
			System.out.println("Item Price  : ₹" + i.price);
			System.out.println("Available Balance : ₹" + coins);
		}
	}
}
