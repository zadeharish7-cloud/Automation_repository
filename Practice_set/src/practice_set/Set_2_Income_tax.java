package practice_set;
import java.util.Scanner;
public class Set_2_Income_tax {
	public static void main(String[] args) {
		// calculate tax
		// no tax till 2.5 lakh
		// after 2.5 lakh to 5 lakh 5%
		//after 5 lakh to 10--> 20%
		// 10 above---------> 30%
		
		Scanner sc=new Scanner(System.in);
		System.out.println(" Please provide me your total income");
		float tax=0;

		float income= sc.nextFloat();
		
		
		
		if(income<=2.5) {
			tax=tax+0;
		} 
		else if( income>2.5f && income<= 5f){
			tax=tax+0.05f*(income-2.5f);
		}else if(income>5f && income <=10f){
			tax=tax+0.05f*(5.0f-2.5f);
			tax=tax+0.2f*(income-5f);
		}else if(income>10f){
			tax=tax+0.05f*(5.0f-2.5f);
			tax=tax+0.2f*(10f-5.0f);
			tax=tax+0.3f*(income-10f);
			
		}
		System.out.println("Total tax paid by Harish is: "+tax);
		
		
	}

}
