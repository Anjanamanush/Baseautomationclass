package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_PageClass {

	public WebDriver driver;
	
	public Login_PageClass(WebDriver driver)//create constructor to invoke methods
	{
		this.driver=driver;//reference variable
		PageFactory.initElements(driver,this);//initElements() initialize elements
			
	}
	@FindBy(xpath="//input[@id='loginform-username']")
	WebElement username;
	@FindBy(xpath="//input[@id='loginform-password']") WebElement password;
	@FindBy(xpath="//button[@class='btn btn-default']") WebElement submit;
	
	public void enterUsernameAndPassword(String usrnme,String paswrd)
	{
		username.sendKeys(usrnme);
		password.sendKeys(paswrd);
	}
	public void clickLoginButton()
	{
		submit.click();
		
	}

}
