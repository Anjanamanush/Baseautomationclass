package test_script;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;

public class JavaScriptExecuterExample {
	public WebDriver driver;
  @Test
  public void scrollDown_scrollup() 
  {
	  JavascriptExecutor executer=(JavascriptExecutor) driver;//initialize driver to javascript executer interface
	  executer.executeScript("window.scrollBy(0,3000)");//scrolled down
	  executer.executeScript("window.scrollBy(0,-2000)");
	  WebElement search=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
	  executer.executeScript("arguments[0].click();", search);
	  search.click();
  }
  @BeforeMethod
  public void beforeMethod() //launch browser and website
  {
	  driver=new ChromeDriver();
	  driver.get("https://www.amazon.in/"); 
	  driver.manage().window().maximize();
  }

  @AfterMethod
  public void afterMethod() {
  }

}
