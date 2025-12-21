package Datatype;

public class practice {
	
		
	// Primitive Datatype
	// numberic datatype
	
	byte a=5;
	static short s=56;
	int i=1234;
	long l=98756945l;
	float f=983.99f;
	double d=89.33333;
	
	// Non-numeric datatype
	
	char c='H';
	int z=9;
	boolean b=(z>8);
	
	// Non-Primitive Datatype
	
	String h="Harish";
	
	
	//-----Instance Method---------
	
	public void Method1 ()
	{
		
		String B="BABA";
		int x=1996;
		System.out.println(B);
		System.out.println(x);
		System.out.println(d);
	}	
	
	
	//----Static Method---------
	
	public static void Smethod ()
	{
		int y=5;
		String o="om";
		System.out.println(y);
		System.out.println(o);
		System.out.println(s);
		
	}	
	public static void main(String[] args) {
		practice z= new practice();
		z.Method1();
		
		practice.Smethod();
		
		

	}

}
