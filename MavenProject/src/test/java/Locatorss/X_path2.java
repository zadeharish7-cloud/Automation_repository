package Locatorss;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class X_path2 {

//	XPath locator is a way to find elements on a web page based
//	on the XML/HTML structure.

//	Why use XPath?
//			When id/class/name are not available
//			To locate complex or dynamic elements

//	⭐ Types of XPath

//	1. Absolute XPath

//	Full path from the root (HTML)
//	Starts with /
//	Fragile: breaks if structure changes
//	/html/body/div[2]/div/ul/li[1]/a

//	2. Relative XPath

//	Partial path from anywhere
//	Starts with //
//	Preferred, stable, used in Selenium
//	example //input[@id='email']

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();

//		1.tagname and attritute:--->

//		Syntax
		// tagname[@attritube=values of attri]

		driver.findElement(By.xpath("//div[@id=\"a-page\"]"));
		driver.findElement(By.xpath("(//div[@class=\"nav-left\"])[2]"));

//		2.tagname and multiple attribute-->

//		Syntax-->
		// tagname[@attritube=values of attri][@attritube2=values of attri2]

		driver.findElement(By.xpath("//div[@class=\"nav-search-facade\"][@data-value=\"search-alias=aps\"]"));
		driver.findElement(By.xpath("//label[@id=\"searchDropdownDescription\"][@for=\"searchDropdownBox\"]"));

		// 3.tagname and multiple attribute with And keyword-->
		driver.findElement(By.xpath("//label[@id=\"searchDropdownDescription\" and @for=\"searchDropdownBox\"]"));
		driver.findElement(By.xpath("//div[@class=\"nav-search-facade\" and @data-value=\"search-alias=aps\"]"));

		// 4.tagname and multiple attribute with OR keyword-->
		driver.findElement(By.xpath("//label[@id=\"searchDropdownDescription\" or @for=\"searchDropdownBox\"]"));
		driver.findElement(By.xpath("//div[@class=\"nav-search-facade\" or @data-value=\"search-alias=aps\"]"));

		// 5.Contains--->
		// tagname[contains(@attritube,(comma)values of attri)]

		driver.findElement(By.xpath("//label[contains(@id,\"searchDropdownDescription\")]"));
		driver.findElement(By.xpath("//meta[contains(@name,\"description\")]"));

		// 6)starts-with
		// tagname[starts-with(@attribute,"value")]
		driver.findElement(By.xpath("//div[starts-with(@id,\"nav-cov\")]"));

		// 7)text
		// tagname[text()="text present"]
		driver.findElement(By.xpath("//a[text()=\"Bestsellers\"]"));
		driver.findElement(By.xpath("//a[text()=\"Today's Deals\"]"));

	}

}
