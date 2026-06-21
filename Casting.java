package up_and_down_casting;

/*Type Casting in java is the process of converting a value from one data type another
It is two types 
1) UpCasting   (Widening) (Implicit)-> Happens automatically,by compiler
2) DownCasting  (Narrowing) (Explicit)-> Have to do manually,programmer must write it

1)UpCasting -> converts a smaller data type to larger data type 

2)DownCasting -> programmer must tell java to converts a larger data type to smaller data type(you accept possible data loss)
 
*/
public class Casting {
	
	public static void main(String []args) {
		//UpCasting();
		DownCasting();
	}
	
	public static void UpCasting() {
		byte Byte=15;               
		short Short=Byte;      //automatic        
		int Int=Short;         //automatic        
		long Long=Int;         //automatic        
		float Float=Long;      //automatic      
		double Double=Float;   //automatic  
	
		char Char='T';               
		int Int1=Char;    //It gives ascii value of char variable  
		
		System.out.println(Char);
		System.out.println(Int1);
		
		System.out.println(Byte);
		System.out.println(Short);
		System.out.println(Int);
		System.out.println(Long);
		System.out.println(Float);
		System.out.println(Double);
	
	}
	public static void DownCasting() {
		double Double=5415.445558;    //Explicit
		float Float=(float)Double;    //Explicit
		long Long=(long)Float;        //Explicit
		int Int=(int)Long;            //Explicit
		short Short=(short)Int;       //Explicit
		byte Byte=(byte)Short;        //Explicit
		
		int Int1=65;            // gives ascii value bring a character
		char Char=(char)Int1;               
		   
		System.out.println(Int1);
		System.out.println(Char);
		
		System.out.println(Byte);
		System.out.println(Short);
		System.out.println(Int);
		System.out.println(Long);
		System.out.println(Float);
		System.out.println(Double);
	}
}
