package com.constructors;

public class ConOverloading {
	int height;
	int width;
	int length;
	int side;

	ConOverloading() {
		this(1);
		System.out.println("no arg called!");

	}

	ConOverloading(int h) {
		this(2,3);
		System.out.println("one arg called!");

		
	}

	ConOverloading(int h, int w) {
		this(2,3,4);
		System.out.println("two arg called!");


	}

	ConOverloading(int h, int w, int l) {
		this(2,3,4,5);
		System.out.println("three arg called!");


	}

	ConOverloading(int h, int w, int l, int s) {
		this.height = h;
		this.width = w;
		this.length = l;
		this.side = s;
		System.out.println("four arg called!");


	}
	void display() {
		System.out.println(height);
		System.out.println(width);
		System.out.println(length);
		System.out.println(side);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConOverloading lo=new ConOverloading();
		lo.display();

	}

}
