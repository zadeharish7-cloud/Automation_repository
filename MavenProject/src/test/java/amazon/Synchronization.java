package amazon;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Synchronization {

//	Synchronization in Selenium means handling timing issues 
//	between script and browser, so elements are ready before actions.

//	1.Implicit Wait
//	2.Explicit Wait
//	3.Thread.Sleep

	public static void main(String[] args) throws InterruptedException {

//		1.Implicit Wait
//global wait time
		WebDriver driver = new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

//	2.Explicit Wait

//		has two ways to declare explicit wait

//		a) Webdriverwait

//		WebDriverWait wait= new WebDriverWait(driver, 10);
//		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy("Locator"));

//		we use webdriverwait as per our requirement

//		b) fluentwait

//		FluentWait<WebDriver>wait=new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(20))
//				.pollingEvery(Duration.ofSeconds(5)).ignoring(Exception);

//		3. Thread.sleep(20);

//		Webdriver Methods:--->

		driver.get("https://www.youtube.com/");
		Thread.sleep(10);
		String title = driver.getTitle();
		System.out.println(title);
		

	}

}
