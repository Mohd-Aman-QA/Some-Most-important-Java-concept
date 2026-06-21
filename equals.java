package dotAnddoubleEquals;

public class equals {

public static void main(String []args) {
		
		String w="aman";
		String w1="aman";
		String a="Aman";
		
		String a1=new String ("Aman");
		
		System.out.println(w==a);        //false
		System.out.println(w==a1);       //false
		System.out.println(w==w1);       //true
		System.out.println(w1==a);       //false
		System.out.println(w1==a1);      //false
		System.out.println(a==a1);       //false

		System.out.println("=============");       

		System.out.println(w.equals(a));        //false
		System.out.println(w.equals(a1));        //false
		System.out.println(w.equals(w1));        //true
		System.out.println(w1.equals(a));        //false
		System.out.println(w1.equals(a1));        //false
		System.out.println(a.equals(a1));        //true
}

}