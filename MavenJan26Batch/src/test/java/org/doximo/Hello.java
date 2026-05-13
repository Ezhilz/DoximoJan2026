package org.doximo;

public class Hello {
	
	
	private int add() {
		int a=10,b=20;
		
		int c=a+b;
		
		return c;

	}
	

	public static void main(String[] args) {
		Hello h=new Hello();
		int total=h.add();
		System.out.println(total);
		
		System.out.println(total/2);

	}

}
