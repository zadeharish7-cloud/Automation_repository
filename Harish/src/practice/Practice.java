package practice;

public class Practice {
	
	// instance Variable ----->
	// Instance varible inside the class outside the method---->
	float f=789.26f;
	
	
	// Stable varible inside the class outside the method----->
    static double d=123.36;	

	
	//----instance method------without Static word, User define method or we can say that non-static word--->
	
	
	public void OmNama () {
		//int a=5;
		//System.out.println(a);
		//System.out.println(f);
		//System.out.println(d);
		
		long l=9874566689l;
		System.out.println(l);
		
	}

	//------------static method---- with static word , user-define method 
	
    public static void ok() {
     //String o="Om Karare";
    	//System.out.println(o);
    	
    	//Practice m= new Practice();
    	
        //System.out.println(m.f);
    	
      //  System.out.println(d);
    	
    	// -------------Local Varible (inside the class and inside the method)---->
    	long l=9874566689l;
		System.out.println(l);
    }
	
	public static void main(String[] args) {
		 Practice o= new Practice();
		 o.OmNama();
		
		ok();
		

	
		
	}

}
