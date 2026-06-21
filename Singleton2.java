package Typesofclass;

public class Singleton2 {

	public static void main(String[]args) {
		Singleton1 obj=Singleton1.getinstance();    //yahan pe hum returntype method ko call kr ke usski value save kr rhe hain 
		System.out.println(obj.hashCode());
		Singleton1 obj1=Singleton1.getinstance();
		System.out.println(obj1.hashCode());
	}
}
