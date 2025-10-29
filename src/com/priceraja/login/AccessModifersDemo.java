package com.priceraja.login;

 class AccessModifersDemo {
	 	
	 	private int i = 10;
	 	String s = "java";
	 	protected double d= 5.5;
	 	protected char ch='a';
	 	
	 public static void main(String[] args) {
		 AccessModifersDemo amd = new AccessModifersDemo();
		 System.out.println(amd.i);
		 System.out.println(amd.s);
		 System.out.println(amd.d);
		 System.out.println(amd.ch);
	}
}
