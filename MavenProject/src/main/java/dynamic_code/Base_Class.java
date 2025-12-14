package dynamic_code;

import java.io.File;
import java.io.IOException;
import java.security.PublicKey;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.safari.SafariDriver;

public class Base_Class {

	public static WebDriver driver;

	public static Actions act;

	public static void launch_browser(String broswer) {

		if (broswer.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (broswer.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else if (broswer.equalsIgnoreCase("firefox")) {
			WebDriver driver = new FirefoxDriver();
		} else if (broswer.equalsIgnoreCase("safari")) {
			WebDriver driver = new SafariDriver();
		}

		System.out.println("The browser launch is as:" + broswer);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}

	public static void HitURL(String Url) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get(Url);
		System.out.println(driver.getTitle());
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

	}

	public static void TakeScreenshot(String fileNamePrefix) throws IOException, InterruptedException {
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		String Filename = fileNamePrefix + ".png";
		File target = new File("./Screenshot/" + Filename);
		FileHandler.copy(source, target);
		System.out.println("Screenshot saved: " + target.getAbsolutePath());
	}

	public static void javascriptexecutor(String input) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript(input);

	}

	public static void keyboardaction() {
		act = new Actions(driver);

		act.keyDown(Keys.PAGE_DOWN).build().perform();
		act.keyDown(Keys.PAGE_UP).build().perform();

	}

	public static void mouseaction(By Path) {
		act = new Actions(driver);
		WebElement ts = driver.findElement(Path);
		act.moveToElement(ts).click().build().perform();
		act.moveToElement(ts).contextClick().build().perform();
		act.moveToElement(ts).click().sendKeys("123456").doubleClick().build().perform();

	}

	public static void draganddrop(By path, By path1, By path2) {
		WebElement IF = driver.findElement(path);
		driver.switchTo().frame(IF);
		act = new Actions(driver);

		WebElement drag = driver.findElement(path1);
		WebElement drop = driver.findElement(path2);
//		act.moveToElement(drag).clickAndHold().moveToElement(drop).release().build().perform();
//	act.dragAndDrop(drag, drop).build().perform();
		act.clickAndHold(drag).release(drop).build().perform();
	}

	public static void slider(By path1, By path2) {
		WebElement mover = driver.findElement(path1);
		driver.switchTo().frame(mover);
		Actions act = new Actions(driver);
		WebElement slider = driver.findElement(path2);
//		act.moveToElement(slider).clickAndHold().moveByOffset(300, 0).build().perform();
//		act.dragAndDropBy(slider, 100, 0).build().perform();
		act.clickAndHold(slider).moveByOffset(200, 0).build().perform();

	}

}
