package com.vendingMachine;

public class Item {
	String name;
	int price;
	String code;

	public Item(String name, int price, String code) {
		super();
		this.name = name;
		this.price = price;
		this.code = code;
	}

	public boolean isFree() {
		String original = code;
		String reverse = "";

		for (int i = original.length() - 1; i >= 0; i--) {
			reverse += original.charAt(i);
		}

		return original.equalsIgnoreCase(reverse);
	}

}
