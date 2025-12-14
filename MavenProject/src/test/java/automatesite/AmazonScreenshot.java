package automatesite;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

import dynamic_code.Base_Class;

public class AmazonScreenshot extends Base_Class {

	public static void main(String[] args) throws IOException {
		launch_browser("Edge");

		TakesScreenshot ts = (TakesScreenshot) driver;

		File source = ts.getScreenshotAs(OutputType.FILE);

		File target = new File("./Screenshot/edgeSS1.png");

		FileHandler.copy(source, target);
		HitURL("https://www.facebook.com/");
		TakesScreenshot ts1 = (TakesScreenshot) driver;

		File source1 = ts1.getScreenshotAs(OutputType.FILE);

		File target1 = new File("./Screenshot/S2.png");

		FileHandler.copy(source1, target1);

	}

}
