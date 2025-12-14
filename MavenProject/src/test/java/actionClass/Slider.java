package actionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import dynamic_code.Base_Class;

public class Slider extends Base_Class {

	public static void main(String[] args) throws InterruptedException {
		launch_browser("chrome");
		Thread.sleep(2000);
		HitURL("https://jqueryui.com/slider/");
		WebElement mover = driver.findElement(By.xpath("//iframe[@class=\"demo-frame\"]"));
		driver.switchTo().frame(mover);
		Actions act = new Actions(driver);
		Thread.sleep(2000);
		WebElement slider = driver.findElement(By.cssSelector("div#slider"));
//		act.moveToElement(slider).clickAndHold().moveByOffset(300, 0).build().perform();
		Thread.sleep(2000);
		act.dragAndDropBy(slider, 100, 0).build().perform();
		act.clickAndHold(slider).moveByOffset(200, 0).build().perform();
		driver.switchTo().defaultContent();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()=\"Sortable\"]")).click();
		
	}

}
