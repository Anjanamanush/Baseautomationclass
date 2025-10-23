package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Inputform_Navigate extends Base {

	public void inputFormnavigate()
	{
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		WebElement messagefield_id=driver.findElement(By.id("single-input-field"));
		System.out.println(messagefield_id.isEnabled());
		messagefield_id.sendKeys("hello");//return true or false
		WebElement showmessage=driver.findElement(By.id("button-one"));
		showmessage.click();		
	}
	public void getTotal()
	{
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		WebElement value_a=driver.findElement(By.id("value-a"));
		value_a.sendKeys("5");
		WebElement value_b=driver.findElement(By.id("value-b"));
		value_b.sendKeys("5");
		WebElement get_total=driver.findElement(By.id("button-two"));
		get_total.click();
	}
	public static void main(String[] args) {
		Inputform_Navigate inputformnavigate=new Inputform_Navigate();
		inputformnavigate.initializeBrowser();
		inputformnavigate.inputFormnavigate();
		inputformnavigate.getTotal();

	}

}
