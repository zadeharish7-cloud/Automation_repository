package practice_set;

public class Browser {
	
	String broswername;
	 public void open() {
		 System.out.println(broswername+" opened");
	 }
	

	public static void main(String[] args) {
		Browser m=new Browser();
		m.broswername="google";
		m.open();
	}

}
