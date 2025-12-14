package amazon;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

import dynamic_code.Base_Class;

public class NewScreenShotMethod extends Base_Class {

	public static void main(String[] args) throws IOException {
		
		String NewScreenShotMethod=System.getProperty("user.dir");
		System.out.println(NewScreenShotMethod);
		
		launch_browser("edge");
		
		TakesScreenshot ts = (TakesScreenshot) driver;

		File source = ts.getScreenshotAs(OutputType.FILE);
//second way to take screenshot
		File target = new File(NewScreenShotMethod+"\\TakeScreenShot\\S1.png");

		FileHandler.copy(source, target);
		

	}

}
