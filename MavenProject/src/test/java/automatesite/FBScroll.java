package automatesite;

import java.io.IOException;

import org.openqa.selenium.JavascriptExecutor;

import dynamic_code.Base_Class;

public class FBScroll extends Base_Class {

	public static void main(String[] args) throws IOException, InterruptedException {
		launch_browser("Edge");
		TakeScreenshot("BroswerLaunch");
		Thread.sleep(5000);
		HitURL("https://www.facebook.com/");
		TakeScreenshot("URLHit");
		Thread.sleep(5000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)"); // scroll down
		TakeScreenshot("scroll down");
		Thread.sleep(5000);
		js.executeScript("window.scrollBy(0,-500)"); // scroll up
		TakeScreenshot("scroll up");
		Thread.sleep(5000);
		js.executeScript("window.scrollTo(0,0)");
		TakeScreenshot("normal Screen");
		Thread.sleep(5000);
		js.executeScript("history.back();");
		TakeScreenshot("back");
		Thread.sleep(5000);
		js.executeScript("history.forward();");
		TakeScreenshot("forward");
		Thread.sleep(5000);
		js.executeScript("location.reload();");
		TakeScreenshot("Refresh");
		Thread.sleep(5000);
		js.executeScript("window.close();");
	}

}
