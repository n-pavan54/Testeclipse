package com.javafundamentals;


class Student{
	int s_id;
	String s_name;
	int s_age;
}
public class FactoryMethod1 {
	
	Student getstudentinfo() {
		Student s=new Student();
		s.s_id=12423;
		s.s_name="Pavan";
		s.s_age=22;
		return s;
	}
	public static void main(String[] args) {
		FactoryMethod1 f=new FactoryMethod1();
		Student s1=f.getstudentinfo();
		System.out.println(s1.s_id);
		System.out.println(s1.s_name);
		System.out.println(s1.s_age);

	}

}
