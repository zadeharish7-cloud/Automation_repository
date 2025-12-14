package actionClass;

import java.io.IOException;

import dynamic_code.Base_Class;

public class AllActionClass extends Base_Class {

	public static void main(String[] args) throws IOException, InterruptedException {
		launch_browser("chrome");
		TakeScreenshot("Launch");
		HitURL("https://jqueryui.com/droppable/");

	}

}
