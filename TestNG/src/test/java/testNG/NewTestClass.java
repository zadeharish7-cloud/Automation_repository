package testNG;

import org.testng.annotations.Test;

public class NewTestClass {
  @Test(dependsOnMethods="method3")
  public void method1() {
	  System.out.println("This is 1st method");
  }
  @Test
  public void method2() {
	  System.out.println("This is 2nd method");
  }
  @Test
  public void method3() {
	  System.out.println("This is 3rd method");
  }
  @Test
  public void method4() {
	  System.out.println("This is 4th method");
  }
  
}
