package Calendar;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import dynamic_code.Base_Class;

public class Calendar extends Base_Class {

	public static void main(String[] args) throws InterruptedException {
		launch_browser("chrome");
		HitURL("https://www.irctc.co.in/nget/train-search");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()=\"OK\"]")).click();
		Thread.sleep(2000);
		WebElement calendar = driver.findElement(By.xpath("(//input[@type=\"text\"])[3]"));
		calendar.click();

		System.out.println("the current date is:"+calendar.getAttribute("value"));
		javascriptexecutor("window.scrollBy(0,100)");
		//select specifc date
		driver.findElement(By.xpath("//button[text()=\"OK\"]")).click();
		driver.findElement(By.xpath("//a[@class=\"ui-state-default ng-tns-c69-9 ui-state-active ng-star-inserted\"]"));
		// select month_year
		WebElement month_year = driver.findElement(By.xpath("//div[@class=\"ui-datepicker-title ng-tns-c69-9\"]"));
		System.out.println("month_year is:"+month_year);
		//inspect next arrow
		driver.findElement(By.xpath("//span[@class=\"ui-datepicker-next-icon pi pi-chevron-right ng-tns-c69-9\"]")).click();
		
		
		
		
	}

}
