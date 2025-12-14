package window_handle;

import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;

import dynamic_code.Base_Class;

public class Window_handle extends Base_Class {

	public static void main(String[] args) throws IOException, InterruptedException {
		launch_browser("chrome");
		Thread.sleep(2000);
		TakeScreenshot("launchchrome");
		HitURL("https://www.naukri.com");
		Thread.sleep(2000);
		TakeScreenshot("naukri.com");
		javascriptexecutor("window.scrollBy(0,document.body.scrollHeight)");
		TakeScreenshot("movenextwindow");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()=\"About us\"]")).click();
		TakeScreenshot("newwindow");
		Thread.sleep(2000);
		Set<String> window_id = driver.getWindowHandles();
		Iterator<String> id = window_id.iterator();
		String parent_id = id.next();
		System.out.println("parent id is as:" + parent_id);
		String child_id = id.next();
		System.out.println("child id is as:" + child_id);
		driver.switchTo().window(child_id);
		driver.findElement(By.xpath("//a[text()=\"BUSINESSES\"]")).click();
		TakeScreenshot("clickonbusinessicon");
		Thread.sleep(2000);
		driver.switchTo().window(parent_id);
		driver.findElement(By.xpath("//a[text()=\"Careers\"]"));
		TakeScreenshot("clickoncareer");
		Thread.sleep(2000);
	}

}
