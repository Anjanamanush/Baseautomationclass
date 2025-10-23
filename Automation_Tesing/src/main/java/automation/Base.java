package automation;

import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
public class Base {

	public WebDriver driver; //WebDriver is an interface
	
	public void initializeBrowser() 
	{
		driver=new ChromeDriver(); //launching driver	'ChromeDriver' is a class
		driver.get("https://selenium.qabible.in/index.php"); //abstract method in WebDriver interface
		driver.manage().window().maximize();
		
		//driver=new FirefoxDriver();
		//driver=new EdgeDriver();
	}
	public void closeAndQuit()
	{
		driver.close(); // the page opened only closed
		driver.quit(); // the complete pages related to that url using get method
	}
	public static void main(String[] args) {
		
		Base browser=new Base();
		browser.initializeBrowser();
	}

}
