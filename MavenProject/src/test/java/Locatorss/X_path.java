package Locatorss;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class X_path {

	public static void main(String[] args) {

		WebDriver driver = new EdgeDriver();

		// 8)Xpath:
		// 1)Tagname and Attribute
		// NOTES : (//tagname[@attribute="value"])[no.]
		// tagname[@attribute="value"]
		driver.findElement(By.xpath("(//link[@rel=\"stylesheet\"])[6]"));
		driver.findElement(By.xpath("//div[@id=\"a-popover-root\"]"));

		// 2)tagname and multiple attribute
		// tagname[@attribute1="value1"][@attribute2="value2"]
		driver.findElement(By.xpath("//div[@class=\"navLeftFooter nav-sprite-v1\"][@id=\"navFooter\"]"));
		driver.findElement(By.xpath("//div[@class=\"nav-div\"][@id=\"nav-link-amazonprime\"]"));

		// 3)tagname,multiple attribute with and operator
		// tagname[@attribute1="value1" and @attribute2="value2"]
		driver.findElement(By.xpath("//div[@class=\"nav-div\" and @id=\"nav-link-amazonprime\"]"));
		driver.findElement(By.xpath("//div[@class=\"nav-div\" and @id=\"nav-link-amazonprime\"]"));

		// 4)tagname,multiple attribute with or operator
		// tagname[@attribute1="value1" or @attribute2="value2"]
		driver.findElement(By.xpath("//div[@id=\"nav-belt-search\" or  @class=\"nav-fil\"]"));
		driver.findElement(By.xpath("//style[@mark=\"aboveNavInjectionCSS\" or @type=\"text/cs\"]"));

		// 5)contains
		// tagname[contains(@attribute,"value")]
		driver.findElement(By.xpath("//meta[contains(@name,\"description\")]"));
		driver.findElement(By.xpath("//div[contains(@id,\"nav-cover\")]"));

		// 6)starts-with
		// tagname[starts-with(@attribute,"value")]
		driver.findElement(By.xpath("//div[starts-with(@id,\"nav-cov\")]"));

		// 7)text
		// tagname[text()="text present"]
		driver.findElement(By.xpath("//a[text()=\"Bestsellers\"]"));
		driver.findElement(By.xpath("//a[text()=\"Today's Deals\"]"));

		// 8. Xpath : parent and child relationship
		// Syntax --->
		// //parenttagname[@parentattribute="value"]//childtagname[@childattribute="value"]
		driver.findElement(By.xpath("//select[@name=\"url\"]//option[@value=\"search-alias=alexa-skills\"]"));

		// 9. current node or self node
		// Syntax ---> //tagname[@attribute="value"]//self::currenttagname
		driver.findElement(By.xpath("//option[@value=\"search-alias=audible\"]//self::option"));

		// 10. Select parent node from child node
		// Syntax ---> childtagname[@child attribute="value"]//parent::parent tagname
		driver.findElement(By.xpath("//option[@value=\"search-alias=mobile-apps\"]//parent::select"));

		// 11. select child node from parent class
		// Syntax ---> //parent tagname[@parent attribute="value"]//child::child tagname
		driver.findElement(By.xpath("(//select[@name=\"url\"]//child::option)[2]"));
		driver.findElement(By.xpath("(//select[@name=\"url\"]//child::option)[10]"));
	}

}
