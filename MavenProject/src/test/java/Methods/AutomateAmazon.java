package Methods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class AutomateAmazon {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();

		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		WebElement searchbar = driver
				.findElement(By.xpath("//form[@class=\"nav-searchbar nav-progressive-attribute\"]"));
		searchbar.click();
		searchbar.sendKeys("Iphone");
		searchbar.clear();
		Thread.sleep(3000);
		searchbar.sendKeys("Redmi");
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("input#nav-search-submit-button")).click();
		Thread.sleep(6000);
		driver.navigate().back();
		driver.findElement(By.xpath("//div[@class=\"nav-search-scope nav-sprite\"]")).click();
		driver.findElement(By.cssSelector("select[aria-describedby=\"searchDropdownDescription\"] :nth-child(4)")).click();

	}

}
