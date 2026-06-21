package Typesofclass;

public class StaticClass {
	
	int a=5;
	static int b=6;
	
	public void m() {
		 System.out.println(a);
		 System.out.println(b);
	}
	
	  public static void main(String []args) {
		  StaticClass obj=new StaticClass();
		  obj.m();
		  System.out.println(A.z);
		  System.out.println(A.y);
	    }

	public static class A{
		
		static int z=1;
		static int y=2;
		 public static void main(String []args) {
		  StaticClass obj=new StaticClass();
			 obj.m();
			 System.out.println(z);
			 System.out.println(y);
		    }
		public void m() {
			 StaticClass obj=new StaticClass();
			 System.out.println(obj.a);
			 System.out.println(b);
		}
		
		
	}
}
