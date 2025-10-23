package automation;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWindow_Handling {

	public WebDriver driver;
	
	public void initializeBrowser()
	{
		driver=new ChromeDriver();
		driver.get("https://webdriveruniversity.com/");
		driver.manage().window().maximize();
		WebElement contact=driver.findElement(By.xpath("//h1[text()='CONTACT US']"));
		contact.click();
		WebElement login_portal=driver.findElement(By.xpath("//h1[text()='LOGIN PORTAL']"));
		login_portal.click();
		String parent=driver.getWindowHandle();//getWindowHandle() single/parent window handling
		System.out.println(parent);
		Set<String> child=driver.getWindowHandles();//getWindowHandles() multiple window handling,
		String title="";
		for(String windows_child:child)
		{
			if(!windows_child.equals(parent)) //exclude parent window
			{
			System.out.println(windows_child);
			driver.switchTo().window(windows_child);//switch to child windows
			//System.out.println(driver.getTitle());//get name of title in console
			title=driver.getTitle();
			}
			if(title.equals("WebDriver | Contact Us"))
			{
				WebElement firstname=driver.findElement(By.xpath("//input[@name='first_name']"));
				firstname.sendKeys("Anjana");
				WebElement lastname=driver.findElement(By.xpath("//input[@name='last_name']"));
				lastname.sendKeys("A S");
			}
			if(title.equals("WebDriver | Login Portal"))
			{
				WebElement username=driver.findElement(By.xpath("//input[@id='text']"));
				username.sendKeys("anjana");
				WebElement password=driver.findElement(By.xpath("//input[@id='password']"));
				password.sendKeys("12345");
				WebElement login=driver.findElement(By.xpath("//button[@id='login-button']"));
				login.click();
			}
		}
		
	}
	public static void main(String[] args) {
		MultipleWindow_Handling multiplewindow_hanling=new MultipleWindow_Handling();
		multiplewindow_hanling.initializeBrowser();

	}

}
