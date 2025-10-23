package test_script;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.Login_PageClass;

public class LoginPage extends Base {
	
  @Test
  @Parameters({"username","password"})//here we use paramater method
  public void verifyValidcredentials(String username,String password) 
  {
	  Login_PageClass loginpage=new Login_PageClass(driver);
	  loginpage.enterUsernameAndPassword(username,password);
	  loginpage.clickLoginButton();
		
  }
  @Test
  public void verifyCorrectusernameIncorrectpassword()
  {
	  Login_PageClass loginpage=new Login_PageClass(driver);
	  loginpage.enterUsernameAndPassword("carol", "12w3e4r");
	  loginpage.clickLoginButton();
  }
  @Test
  public void verifyIncorrectusernameCorrectpassword()
  {
	  Login_PageClass loginpage=new Login_PageClass(driver);
	  loginpage.enterUsernameAndPassword("car", "1q2w3e4r");
	  loginpage.clickLoginButton();
  }
  @Test(dataProvider ="credentials")//instead of creating multiple method we can use data provider
  public void verifyIncorrectusernameIncorrectpassword(String username,String password)
  {
	  Login_PageClass loginpage=new Login_PageClass(driver);
	  loginpage.enterUsernameAndPassword(username,password);
	  loginpage.clickLoginButton();
  }
  
  @DataProvider(name="credentials")
  public Object[][] testData()
  {
	  Object data[][]= {{"abc","1233"},{"carol","1q2w3e4r"}};
	  return data;
		  
  }
  
}
