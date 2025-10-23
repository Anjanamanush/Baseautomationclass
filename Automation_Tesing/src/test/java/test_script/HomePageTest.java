package test_script;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomepageClass;
import pages.Login_PageClass;

public class HomePageTest extends Base {
  @Test
  public void selectDropdownAndClicklogout() 
  {
	  Login_PageClass loginpage=new Login_PageClass(driver);
	  loginpage.enterUsernameAndPassword("carol", "1q2w3e4r");
	  loginpage.clickLoginButton();
	  
	  HomepageClass homepageclass=new HomepageClass(driver);
	  homepageclass.selectFromDropdown();
	  homepageclass.clickLogOutButton();
	  
  }
}
