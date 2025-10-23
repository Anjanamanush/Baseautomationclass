package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomepageClass {

	public WebDriver driver;
	
	public HomepageClass(WebDriver driver)//create constructor to invoke methods
	{
		this.driver=driver;//reference variable
		PageFactory.initElements(driver,this);//initElements() initialize elements
			
	}
	
	@FindBy(xpath="//a[@class='dropdown-toggle']")WebElement carol_dropdown;
	
	@FindBy(xpath="//a[@class='logout-btn']")WebElement logout;
	
	public void selectFromDropdown()
	{
		carol_dropdown.click();
	}
	public void clickLogOutButton()
	{
		logout.click();
		
	}
	
}
