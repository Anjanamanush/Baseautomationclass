package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames_Handling {

	public WebDriver driver;
	public void initializeBrowser() 
	{
		driver=new ChromeDriver(); //launching driver 'ChromeDriver' is a class
		driver.get("https://demo.guru99.com/test/guru99home/"); //abstract method in WebDriver interface
		driver.manage().window().maximize();
		
		WebElement iframe_jmetr=driver.findElement(By.xpath("//iframe[@id='a077aa5e']"));//creare webelement for iframe
		driver.switchTo().frame(iframe_jmetr);
		WebElement jmeterclick=driver.findElement(By.xpath("//img[@src='Jmeter720.png']"));
		jmeterclick.click();
	}
	public static void main(String[] args) {
		Frames_Handling frameshandling=new Frames_Handling();
		frameshandling.initializeBrowser();

	}

}
