package website;

import java.io.IOException;

import dynamic_code.Base_Class;

public class IDFC extends Base_Class {

	public static void main(String[] args) throws IOException, InterruptedException {
		launch_browser("chrome");
		TakeScreenshot("launchchrome");
		Thread.sleep(2000);
		HitURL("https://www.my.idfcfirstbank.com/");
		TakeScreenshot("openIDFC");
		Thread.sleep(2000);
		keyboardaction();
		TakeScreenshot("pageDownandUP");
		Thread.sleep(2000);
		

	}

}
