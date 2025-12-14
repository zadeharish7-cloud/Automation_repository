package actionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import dynamic_code.Base_Class;

public class Keyboardactions extends Base_Class {

	public static void main(String[] args) {

//		1.Keyboardaction method-->

//		1.sendkey();--> for page up and page down
//		2.keydown();--> for press key
//		3.Keyup();---> for release key
		launch_browser("chrome");
		HitURL("https://www.jeevansathi.com/");

		Actions act = new Actions(driver);

		act.keyDown(Keys.PAGE_DOWN).build().perform();
		act.keyDown(Keys.PAGE_DOWN).build().perform();
		act.keyDown(Keys.PAGE_DOWN).build().perform();
		act.keyDown(Keys.PAGE_UP).build().perform();
		act.keyDown(Keys.PAGE_UP).build().perform();
		act.keyDown(Keys.PAGE_UP).build().perform();
		WebElement firstname = driver.findElement(By.cssSelector("input#email"));
		firstname.click();
		firstname.sendKeys("Harish@123");

		act.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).build().perform();
		act.keyDown(Keys.TAB).build().perform();
		act.keyDown(Keys.TAB).build().perform();
		act.keyDown(Keys.TAB).build().perform();
		act.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).build().perform();
	}

}
