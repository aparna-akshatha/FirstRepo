package com.priceraja.login;

 class AccessModifersDemo1 {
	 private int i = 10;
	 public int getI() {
		return i;
	}

	 public String getS() {
		 return s;
	 }

	 public double getD() {
		 return d;
	 }

	 public char getCh() {
		 return ch;
	 }

	 String s ="java";
	 protected double d = 5.5;
	 protected char ch = 'a';

	public static void main(String[] args) {
		}
}
 class Sample extends AccessModifersDemo1 {
	 public static void main(String[] args) {
		 Sample s1 = new Sample();
//		 System.out.println(s1.i);   //CTE
		 System.out.println(s1.s);
		 System.out.println(s1.d);
		 System.out.println(s1.ch);
		}
 }