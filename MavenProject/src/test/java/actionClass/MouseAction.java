package actionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import dynamic_code.Base_Class;

public class MouseAction extends Base_Class {

	public static void main(String[] args) {

		launch_browser("chrome");
		HitURL("https://www.railyatri.in/");
		Actions act = new Actions(driver);

		WebElement ts = driver.findElement(By.xpath("//input[@placeholder=\"Enter your PNR\"]"));
		act.moveToElement(ts).click().build().perform();
		act.moveToElement(ts).contextClick().build().perform();
		act.moveToElement(ts).click().sendKeys("123456").doubleClick().build().perform();
		
	}

}
