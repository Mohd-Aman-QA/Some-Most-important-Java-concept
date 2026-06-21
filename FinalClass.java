package Typesofclass;

public class FinalClass { //final keyword jab class me use krte hain to ( base class )extend nahi hoti hai

	static final int a=2;               /*final keyword jab variable me use krte hain to 
                                             value initialize krna compulsory hota hai. eske baad value change
                                                   nahi kr sakte */
public static void main(String []args) { 
//a=3;
}
public final void m() {             // final keyword jab method me use krte hain to method override nahi hoga 
System.out.println(a);          //lekin extend class me same naam ka method nahi hai to extend hojayega 
}
}
//final ko ham teen jaghah use kr sakte hain (variable ,method ,class)

