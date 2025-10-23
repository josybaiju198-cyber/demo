package testng_programs;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Multiple_test {
  @Test
  public void f1() {
	  WebDriver Driver=new ChromeDriver();
	  Driver.get("https://www.netflix.com/in/login");
  }
  
  @Test
  public void f2() {
	  WebDriver Driver=new ChromeDriver();
	  Driver.get("https://www.blazedemo.com/purchase.php");
	  
  }
  
  @Test
  public void f3() {
	  WebDriver Driver=new ChromeDriver();
	  Driver.get("https://www.facebook.com/reg/");
  }
}

