package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Alert_Handling extends Base {

	public void alertHandling()
	{
		driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
		WebElement clickme=driver.findElement(By.xpath("//button[@class='btn btn-success']"));
		clickme.click();
		driver.switchTo().alert().accept();//accept() alert show ok ,dismiss() for cancel
		
	}
	public void alertWarning()
	{
		driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
		WebElement warning_cancel=driver.findElement(By.xpath("//button[@class='btn btn-warning']"));
		warning_cancel.click();
		driver.switchTo().alert().dismiss();//dismiss() for cancel		
	}
	public void alert_prompt()
	{
		driver.navigate().to("https://selenium.qabible.in/javascript-alert.php");
		WebElement alert_prompt=driver.findElement(By.xpath("//button[@class='btn btn-danger']"));
		alert_prompt.click();
		driver.switchTo().alert().sendKeys("hai");//pass messages to alert box
		driver.switchTo().alert().accept();
	}
	public static void main(String[] args) {
		Alert_Handling alert_handling=new Alert_Handling();
		alert_handling.initializeBrowser();
		alert_handling.alertHandling();
		alert_handling.alertWarning();
		alert_handling.alert_prompt();
	}

}
