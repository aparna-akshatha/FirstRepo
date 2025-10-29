package com.priceraja.login;
class gettersAndSetters {
	private int i;
	private double d;
	public void setI(int i)
	{
		this.i=i;
	}
	public void setD(double d)
	{
		this.d=d;
	}
	public int getI()
	{
		return i;
	}
	public double getD()
	{
		return d;
	}
	public static void main(String[] args) {
		gettersAndSetters gas = new gettersAndSetters();
		gas.setI(50);
		gas.setD(50.4);
		System.out.println(gas.getI());
		System.out.println(gas.getD());
	}
}
