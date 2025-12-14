package actionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import dynamic_code.Base_Class;

public class DragAndDrop extends Base_Class {

	public static void main(String[] args) {
		launch_browser("chrome");
		HitURL("https://jqueryui.com/droppable/");
		WebElement IF = driver.findElement(By.xpath("//iframe[@class=\"demo-frame\"]"));
		driver.switchTo().frame(IF);
		Actions act = new Actions(driver);

		WebElement drag = driver.findElement(By.cssSelector("div#draggable"));
		WebElement drop = driver.findElement(By.cssSelector("div#droppable"));
//		act.moveToElement(drag).clickAndHold().moveToElement(drop).release().build().perform();
//	act.dragAndDrop(drag, drop).build().perform();
		act.clickAndHold(drag).release(drop).build().perform();
	
	}

}
