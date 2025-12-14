package Alerts;

import java.io.IOException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import dynamic_code.Base_Class;

public class PromptAleart extends Base_Class{

	public static void main(String[] args) throws InterruptedException, IOException {
		launch_browser("chrome");
		Thread.sleep(2000);
		TakeScreenshot("openchrome");
		HitURL("https://demo.automationtesting.in/Alerts.html");
		Thread.sleep(2000);
		TakeScreenshot("Hitdemosite");
		driver.findElement(By.xpath("(//a[@data-toggle=\"tab\"])[3]")).click();
		Thread.sleep(2000);
		TakeScreenshot("1stObject");
		driver.findElement(By.xpath("//button[@class=\"btn btn-info\"]")).click();
		Thread.sleep(2000);
		Alert prompt = driver.switchTo().alert();
		Thread.sleep(2000);
		prompt.sendKeys("HarishZ");
		Thread.sleep(2000);
		prompt.accept();
		Thread.sleep(2000);
		WebElement text = driver.findElement(By.cssSelector("p#demo1"));
		System.out.println("text is:"+text.getText());
		
		

	}

}
