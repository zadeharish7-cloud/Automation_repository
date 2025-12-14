package Alerts;

import java.io.IOException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import dynamic_code.Base_Class;

public class ConfirmationAleart extends Base_Class{

	public static void main(String[] args) throws IOException, InterruptedException {
		launch_browser("chrome");
		Thread.sleep(2000);
		TakeScreenshot("openchrome");
		HitURL("https://demo.automationtesting.in/Alerts.html");
		Thread.sleep(2000);
		TakeScreenshot("Hitdemosite");
		driver.findElement(By.xpath("(//a[@data-toggle=\"tab\"])[2]")).click();
		Thread.sleep(2000);
		TakeScreenshot("CLICKOKANDCANCEL");	
		driver.findElement(By.xpath("//button[@onclick=\"confirmbox()\"]")).click();
		Alert confirmation = driver.switchTo().alert();
//		confirmation.accept();
		confirmation.dismiss();
		Thread.sleep(2000);
		TakeScreenshot("CLICKOKANDCANCEL");	
		WebElement text = driver.findElement(By.cssSelector("p#demo"));
		System.out.println(text.getText());
		
		
		
		
		

	}

}
