package automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Checkbox_Radiobutton extends Base {

	public void checkbox()
	{
		driver.navigate().to("https://selenium.qabible.in/check-box-demo.php");
		WebElement checkbox=driver.findElement(By.xpath("//input[@id='gridCheck']"));//locate checkbox
		System.out.println(checkbox.isSelected());//return false
		checkbox.click();	
		System.out.println(checkbox.isSelected());//return true
	}
	public void radioButton()
	{
		driver.navigate().to("https://selenium.qabible.in/radio-button-demo.php");
		WebElement radio=driver.findElement(By.xpath("//input[@id='inlineRadio1']"));//locate radiobutton
		radio.click();
	}
	public void multipleCheckbox_selection() //here we use findElements() method
	{
		driver.navigate().to("https://selenium.qabible.in/check-box-demo.php");
		List<WebElement> multiple_checkbox=driver.findElements(By.xpath("//input[@class='check-box-list']"));
		for(WebElement boxes:multiple_checkbox)
		{
			boxes.click();
		}
		
	}
	public void multipleTextbox()
	{
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		List<WebElement> multipletext=driver.findElements(By.className("form-control"));
		for(WebElement text_box:multipletext)
		{
			text_box.sendKeys("Hello World");
		}
	}
	public static void main(String[] args) {
		Checkbox_Radiobutton check_box=new Checkbox_Radiobutton();
		check_box.initializeBrowser();
		check_box.checkbox();
		check_box.radioButton();
		check_box.multipleCheckbox_selection();
		check_box.multipleTextbox();
	}

}
