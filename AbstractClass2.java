package Typesofclass;

public class AbstractClass2 extends  AbstractClass1 {

	public static void main(String[]args) {
		AbstractClass2 obj=new AbstractClass2();
		obj.m();
		obj.m1();
	}

	@Override
	public void m() {
		// TODO Auto-generated method stub
		System.out.println("aman");
	}

	@Override
	public void m1() {
		// TODO Auto-generated method stub
		System.out.println("aman11");
	}
}

