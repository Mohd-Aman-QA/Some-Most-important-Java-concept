package Typesofclass;

import Typesofclass.NestedClass.InnerClass1.InnerClass2;
import Typesofclass.NestedClass.InnerClass1.InnerClass2.InnerClass3;
import Typesofclass.NestedClass.InnerClass1.InnerClass2.InnerClass3. InnerClass4 ;

public class NestedClass {

	int a=4;
	private int b=6;
	
	public void m1() {
		System.out.println("nested class or outermost class ");
		System.out.println(a);
		System.out.println(b);
//		System.out.println(a1);
//		System.out.println(b1);
	}
	
	public static void main(String []args) {
		NestedClass obj=new NestedClass();
		obj.m1();
		InnerClass1 obj1=obj.new InnerClass1();
		obj1.m1();
		InnerClass2 obj2=obj1.new InnerClass2();
		obj2.m1();
	     InnerClass3 obj3=obj2.new InnerClass3();
		obj3.m1();
	    InnerClass4 obj4=obj3.new  InnerClass4();
		obj4.m1();
	}
	
	public class InnerClass1{
		public static void main(String []args) {
			NestedClass obj=new NestedClass();
			InnerClass1 obj1=obj.new InnerClass1();
			obj1.m1();
		}
		
		int a1=10;
		private int b1=20;
		
		public void m1() {
			System.out.println("inner class1 ");
			System.out.println(a);
			System.out.println(b);
			System.out.println(a1);
			System.out.println(b1);
//			System.out.println(a2);
//			System.out.println(b2);
		
		}
		public class InnerClass2{
			int a2=30;
			private int b2=40;
			
			public void m1() {
				System.out.println("inner class2 ");
				System.out.println(a);
				System.out.println(b);
				System.out.println(a1);
				System.out.println(b1);
				System.out.println(a2);
				System.out.println(b2);
//				System.out.println(a3);
//				System.out.println(b3);
			}
			public class InnerClass3{
				int a3=50;
				private int b3=60;
				
				public void m1() {
					System.out.println("inner class3 ");
					System.out.println(a);
					System.out.println(b);
					System.out.println(a1);
					System.out.println(b1);
					System.out.println(a2);
					System.out.println(b2);
					System.out.println(a3);
					System.out.println(b3);
//					System.out.println(a4);
//					System.out.println(b4);
				}
				
				public class InnerClass4{
					int a4=70;
					private int b4=80;
					
					public void m1() {
						System.out.println("inner class4 or innermost class");
						System.out.println(a);
						System.out.println(b);
						System.out.println(a1);
						System.out.println(b1);
						System.out.println(a2);
						System.out.println(b2);
						System.out.println(a3);
						System.out.println(b3);
						System.out.println(a4);
						System.out.println(b4);
				}
			}
	   }
			
	}
  }
}

