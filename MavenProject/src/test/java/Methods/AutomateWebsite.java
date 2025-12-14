package Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class AutomateWebsite {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://en-gb.facebook.com/login/");
		Thread.sleep(5000);
		WebElement email = driver.findElement(By.cssSelector("input#email"));
		email.click();
		email.sendKeys("zadeharish777@gmail.com");
		email.clear();
		email.sendKeys("zadeharish7@gmail.com");
		System.out.println("email" + email.getTagName());
		System.out.println("email" + email.getAttribute("id"));
		System.out.println("email" + email.getText());
		Thread.sleep(5000);

		WebElement pass = driver.findElement(By.cssSelector("input#pass"));
		pass.click();
		pass.sendKeys("123456");
		System.out.println("pass is:" + pass.getSize());
		Thread.sleep(5000);
		driver.findElement(By.xpath("//div[@class=\"_9lsb _9ls8\"]"));
		Thread.sleep(5000);

		WebElement login = driver.findElement(By.cssSelector("button#loginbutton"));
		System.out.println(login.isDisplayed());
		System.out.println(login.isEnabled());
		System.out.println(login.isSelected());
System.out.println(login.getLocation());
System.out.println(login.getText());
System.out.println(login.getSize());
		
		login.click();
		driver.findElement(By.xpath("//a[@class=\"_97w4\"]")).click();
		Thread.sleep(5000);
		driver.navigate().refresh();
		Thread.sleep(5000);
		driver.navigate().back();
		Thread.sleep(5000);
		driver.navigate().forward();

	}

}
