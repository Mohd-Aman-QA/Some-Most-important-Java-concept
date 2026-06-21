package Typesofclass;

public class WrapperClass {

	public static void main(String[]args) {
		m();
	}
	
	public static void m() {
		
	//	PRIMITIVE TO NON-PRIMITIVE DATATYPE [WRAPPER OR AUTOBOXING] 
		
//	primitive datatype	       Wrapper class
	byte b=1;                  //Byte
	short s=2;                 //Short
	int i=3;                   //Integer
	long l=4l;                 //Long
	float f=5.1f;              //Float
	double d=6.2d;             //Double 
	char c='T';                //Character
	boolean b1=true;           //Boolean
	
	Byte byte1 =new Byte(b);
	System.out.println("byte datatype");
	System.out.println("primitive :"+b);
	System.out.println("non-primitive :"+byte1);
	
	Short short1=new Short(s);
	System.out.println("short datatype");
	System.out.println("primitive :"+s);
	System.out.println("non-primitive :"+ short1);
	
	Integer integer1=new Integer(i);
	System.out.println("integer datatype");
	System.out.println("primitive :"+i);
	System.out.println("non-primitive :"+ integer1);
	
	Long long1 =new Long(l);
	System.out.println("long datatype");
	System.out.println("primitive :"+l);
	System.out.println("non-primitive :"+ long1);
	
	Float float1=new Float(f);
	System.out.println("float datatype");
	System.out.println("primitive :"+f);
	System.out.println("non-primitive :"+ float1);
	
	Double double1 =new Double(d);
	System.out.println("double datatype");
	System.out.println("primitive :"+d);
	System.out.println("non-primitive :"+ double1);
	
	Character character1 =new Character(c);
	System.out.println("charater datatype");
	System.out.println("primitive :"+c);
	System.out.println("non-primitive :"+ character1);
	
	Boolean boolean1=new Boolean(b1);
	System.out.println("boolean datatype");
	System.out.println("primitive :"+b1);
	System.out.println("non-primitive :"+ boolean1);
	
	
// NON-PRIMITIVE TO PRIMITIVE DATATYPE [UNWRAPPING OR UNBOXING]	
	
	byte a=byte1;
	System.out.println(a);
	short a1=short1;
	System.out.println(a1);
	int a2= integer1;
	System.out.println(a2);
	long a3=long1;
	System.out.println(a3);
	float a4=float1;
	System.out.println(a4);
	double a5=double1;
	System.out.println(a5);
	char a6=character1;
	System.out.println(a6);
	boolean a7=boolean1;
	System.out.println(a7);
	}
}
