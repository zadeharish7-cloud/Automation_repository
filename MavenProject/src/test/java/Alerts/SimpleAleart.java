package Alerts;

import java.io.IOException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import dynamic_code.Base_Class;

public class SimpleAleart extends Base_Class {

	public static void main(String[] args) throws IOException, InterruptedException {

		launch_browser("chrome");
		Thread.sleep(2000);
		TakeScreenshot("openchrome");
		HitURL("https://demo.automationtesting.in/Alerts.html");
		Thread.sleep(2000);
		TakeScreenshot("Hitdemosite");
		driver.findElement(By.xpath("//a[@data-toggle=\"tab\"]")).click();
		Thread.sleep(2000);
		TakeScreenshot("Click1stelement");
		driver.findElement(By.xpath("//button[@class=\"btn btn-danger\"]")).click();
		Thread.sleep(2000);
		TakeScreenshot("Click2stelement");
		Alert simple = driver.switchTo().alert();
		simple.accept();

		
		
	}

}
