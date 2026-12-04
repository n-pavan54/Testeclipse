package com.javafundamentals;

class TwoStudents {
	int id;
	String name;
	int age;
}

public class FactoryMethod2 {
	TwoStudents method(int id, String name, int age) {
		TwoStudents s = new TwoStudents();
		s.id = id;
		s.name = name;
		s.age = age;
		return s;
	}

//	TwoStudents method1() {
//		TwoStudents s1=new TwoStudents();
//		s1.id=9959;
//		s1.name="Devaa";
//		s1.age=24;
//		return s1;
//		
//	}
	public static void main(String[] args) {

		FactoryMethod2 f2 = new FactoryMethod2();
		TwoStudents t = f2.method(999, "Divuu", 21);
		TwoStudents t1 = t;
		t1.name="pavan";
//				f2.method(111, "Archuu", 19);
//		System.out.println(t.id);
		System.out.println(t.name);
//		System.out.println(t.age);
//		System.out.println(t1.id);
		System.out.println(t1.name);
//		System.out.println(t1.age);
//		TwoStudents s3=f2.method();
//		TwoStudents s4=f2.method1();
//		System.out.println(s3.id);
//		System.out.println(s3.name);
//		System.out.println(s3.age);
//		System.out.println(s4.id);
//		System.out.println(s4.name);
//		System.out.println(s4.age);
//		
	}

}
