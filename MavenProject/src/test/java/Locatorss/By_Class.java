package Locatorss;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class By_Class {

	public static void main(String[] args) {
WebDriver driver=new EdgeDriver();
		
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.findElement(By.className("vjs-styles-defaults"));
		driver.findElement(By.className("vjs-styles-dimensions"));
		
		driver.findElement(By.name("twitter:card"));
		driver.findElement(By.name("twitter:site:id"));
		
		driver.findElement(By.linkText("Today's Deals"));
		driver.findElement(By.linkText("MX Player"));
		
		driver.findElement(By.partialLinkText("Today's "));
		driver.findElement(By.partialLinkText("MX "));

		driver.findElement(By.tagName("h2"));
		driver.findElement(By.tagName("ul"));

	}

}
