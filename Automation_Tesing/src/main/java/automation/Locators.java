package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Locators extends Base {

	public void idLocators()
	{
		WebElement messagefield_id=driver.findElement(By.id("single-input-field"));
		//findElement() abstract method ,By is a class used to get method id
		WebElement value_a_filed=driver.findElement(By.id("value-a"));
		WebElement value_b_field_id=driver.findElement(By.id("value-b"));
		WebElement meassageone_field_id=driver.findElement(By.id("message-one"));
	}
	public void classLocator()
	{
		WebElement messagefield_class=driver.findElement(By.className("header-top"));
		WebElement top_logo_class=driver.findElement(By.className("top-logo"));
		WebElement mt5_class=driver.findElement(By.className("mt-5"));
		WebElement mbsec_class=driver.findElement(By.className("mb-sec"));
	}
	public void nameLocator()
	{
		WebElement messagefield_name=driver.findElement(By.name("viewport"));
		WebElement description_name=driver.findElement(By.name("description"));
		WebElement keywords_name=driver.findElement(By.name("keywords"));
		WebElement author_name=driver.findElement(By.name("author"));
	}
	public void linkLocator()
	{
		WebElement radiobutton_link=driver.findElement(By.linkText("Radio Buttons Demo"));
		WebElement simpleform_link=driver.findElement(By.linkText("Simple Form Demo"));
		WebElement checkbox_link=driver.findElement(By.linkText("Checkbox Demo"));
		WebElement selectinput_link=driver.findElement(By.linkText("Select Input"));
		
	}
	public void partialLinkLocator()
	{
		WebElement partiallink_locator=driver.findElement(By.partialLinkText("Radio Buttons"));
		WebElement par_simpleform_link=driver.findElement(By.linkText("Simple Form"));
		WebElement par_checkbox_link=driver.findElement(By.linkText("Checkbox"));
		
	}
	
	public void fullXpathLocator()
	{
		WebElement xpath_locator=driver.findElement(By.xpath("/html/body/section/div/div/div[2]/div[1]/div/div[2]/form/button")); //absolute xpath
		WebElement relative_xpath=driver.findElement(By.xpath("//input[@id='single-input-field']")); // relative xpath
		WebElement relative_xpath_btn=driver.findElement(By.xpath("//button[@id='button-one']"));
	}
	public void cssSelector()
	{
		WebElement message_selector=driver.findElement(By.cssSelector("input#single-input-field"));// tag and attribute
		WebElement class_selector=driver.findElement(By.cssSelector("div.top-logo"));//tag and class
		WebElement tagandattribute=driver.findElement(By.cssSelector("button[id=button-one]")); //tag[attributetype=value]
		WebElement tagandattribute_class=driver.findElement(By.cssSelector("div[class=top-logo]"));
		WebElement tagandclass=driver.findElement(By.cssSelector("div.top-logo[class=top-logo]"));
		
	}
	
	public static void main(String[] args) {
		

	}

}
