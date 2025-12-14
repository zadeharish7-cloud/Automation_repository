package automatesite;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;

import dynamic_code.Base_Class;

public class AmazonAutomate extends Base_Class {

	public static void main(String[] args) throws IOException, InterruptedException {
		launch_browser("chrome");
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File target = new File("./Screenshot/Chromeopen.png");
		FileHandler.copy(source, target);
		HitURL("https://www.amazon.in/");
		Thread.sleep(5000);
		TakesScreenshot ts1 = (TakesScreenshot) driver;
		File source1 = ts1.getScreenshotAs(OutputType.FILE);
		File target1 = new File("./Screenshot/openamazon.png");
		FileHandler.copy(source1, target1);
		Thread.sleep(5000);
		WebElement searchbar = driver.findElement(By.cssSelector("input#twotabsearchtextbox"));
		searchbar.click();
		Thread.sleep(5000);
		TakesScreenshot ts2 = (TakesScreenshot) driver;
		File source2 = ts2.getScreenshotAs(OutputType.FILE);
		File target2 = new File("./Screenshot/searchbarclick.png");
		FileHandler.copy(source2, target2);
		Thread.sleep(5000);
		searchbar.sendKeys("Iphone");
		Thread.sleep(5000);
		TakesScreenshot ts3 = (TakesScreenshot) driver;
		File source3 = ts3.getScreenshotAs(OutputType.FILE);
		File target3 = new File("./Screenshot/TypeIPhone.png");
		FileHandler.copy(source3, target3);
		Thread.sleep(5000);
		searchbar.clear();
		Thread.sleep(5000);
		TakesScreenshot ts4 = (TakesScreenshot) driver;
		File source4 = ts4.getScreenshotAs(OutputType.FILE);
		File target4 = new File("./Screenshot/Cleartext.png");
		FileHandler.copy(source4, target4);
		Thread.sleep(5000);

		searchbar.sendKeys("redmi");
		Thread.sleep(5000);
		TakesScreenshot ts5 = (TakesScreenshot) driver;
		File source5 = ts5.getScreenshotAs(OutputType.FILE);
		File target5 = new File("./Screenshot/Cleartext.png");
		FileHandler.copy(source5, target5);
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@id=\"nav-search-submit-button\"]")).click();
		

	}

}
