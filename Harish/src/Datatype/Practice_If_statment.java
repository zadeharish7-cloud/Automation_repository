package Datatype;

public class Practice_If_statment {

	public static void main(String[] args) {

	// 1. find out the largest and smallest values among provided values:
		
		int rollnumber1=101;
		int rollnumber2=120;
		
		// For two values we have to use the if_statement method
		
		// find out smallest number:
		
		if(rollnumber1<rollnumber2) {
			System.out.println("This rollnumber is Smallest:"+rollnumber1);
			
		}else {
			
			System.out.println("This rollnumber is largest:"+rollnumber2);
		}
			
			if(rollnumber1>rollnumber2) {
				System.out.println("This rollnumber is Smallest:"+rollnumber1);
				
			}else {
				
				System.out.println("This rollnumber is largest:"+rollnumber2);
				
			}
			
			
			// 2. find out the largest and smallest values among provided values:

			int x=78;
			int y=69;
			int z=101;
			
			// by using the if_else_if method:
			
			// find out largest values:
			
			if (x>y && y>z) {
				
				System.out.println(x+": is the largest values");
			} else if (z>x&& y>x ) {
				System.out.println(y+": is the largest vavlue");
			} else {
				System.out.println(z+": is the largest value");
			}
			
			// find out smallest values:
			
			if(x<y&& x<z) {
				System.out.println(x+": is the smallest values");
			} else if(y<x&& y<z) {
				System.out.println(y+": is the smallest value");
			} else {
				System.out.println(z+": is the smallest values");
				
			}
			
			
		
					
					
					
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
		}
		
		
	}

