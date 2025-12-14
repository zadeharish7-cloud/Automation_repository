package automatesite;

import java.io.IOException;

import dynamic_code.Base_Class;

public class facebookAutomate extends Base_Class{
	
	
	public static void main(String[] args) throws IOException, InterruptedException {
		launch_browser("edge");
		TakeScreenshot("launchbrowser");
		HitURL("https://www.facebook.com/");
		TakeScreenshot("openfB");
		
	}

}
