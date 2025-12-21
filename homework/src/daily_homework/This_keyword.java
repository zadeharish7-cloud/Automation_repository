package daily_homework;

public class This_keyword {

	public This_keyword() {
		this("Harish");
		System.out.println("This is userdefine constructor");
	}

	public This_keyword(int a) {
		System.out.println("this is Int");
	}

	public This_keyword(long a) {
		this(12);
		System.out.println("this is Long");
	}

	public This_keyword(float a) {
		this(123456l);
		System.out.println("this is Float");
	}

	public This_keyword(double a) {
		this(12.5f);
		System.out.println("this is double");
	}

	public This_keyword(char a) {
		this(12.55);
		System.out.println("this is char");
	}

	public This_keyword(boolean a) {
		this('h');
		System.out.println("this is boolean");
	}

	public This_keyword(String a) {
		this(false);
		System.out.println("this is String");
	}

	public static void main(String[] args) {
		This_keyword m = new This_keyword();

	}

}
