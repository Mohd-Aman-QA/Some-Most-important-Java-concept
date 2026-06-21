package Typesofclass;

public class Singleton1 {
	
	private static Singleton1 obj=null;

	public static void main (String []args) {
		
	}
	
     private Singleton1() {
		
	  }

  public static Singleton1 getinstance() {   //singleton class ka ek baar hi obj banta hai 
	  if(obj==null)
	  {
	obj=new Singleton1();
	}
	return obj;
 }
}
