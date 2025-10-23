package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Handling_dropdown extends Base {
	
	public void handlingDropdown()
	{
		driver.navigate().to("https://selenium.qabible.in/select-input.php");
		WebElement select_dropdown=driver.findElement(By.xpath("//select[@id='single-input-field']"));
		Select select=new Select(select_dropdown);
		//select.selectByVisibleText("Red");// selectByVisibleText()method
		//select.selectByValue("Green"); //selectByValue() method
		select.selectByIndex(1);// selectByIndex() method
		
		
	}

	public static void main(String[] args) {
		Handling_dropdown selectdropdown=new Handling_dropdown();
		selectdropdown.initializeBrowser();
		selectdropdown.handlingDropdown();

	}

}
