package automation;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {
	public WebDriver driver;
	
	public void fileUploadsendkeys()
	{
		driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/upload");
		driver.manage().window().maximize();
		WebElement choosefile=driver.findElement(By.xpath("//input[@id='file-upload']"));
		choosefile.sendKeys("C:\\Users\\HP\\Downloads\\test_plan.docx");//choosefile using sendKeys() method.no need to use click action
		WebElement submit=driver.findElement(By.xpath("//input[@id='file-submit']"));
		submit.click();
	}
	//if sendKeys() method does not work we can choose robotclass
	public void fileuploadforRobotClass() throws AWTException
	{
		driver=new ChromeDriver();
		driver.get("https://www.ilovepdf.com/pdf_to_word");
		driver.manage().window().maximize();
		WebElement selectpdf=driver.findElement(By.xpath("//a[@id='pickfiles']"));
		selectpdf.click();
		//copy pdf path
		StringSelection stringselection=new StringSelection("C:\\Users\\HP\\Downloads\\SUBIN SALARY SLIP (1).pdf");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringselection,null);
		//ToolKit class and getDefaultToolkit(),getSystemClipboard()- is used to copy to clipboard.
		//setContents()- pass arguments
		Robot robo=new Robot();
		robo.delay(1000);
		robo.keyPress(KeyEvent.VK_CONTROL);//vk-virtualkeys, KeyEvent- class.keyPress()-method
		robo.keyPress(KeyEvent.VK_V);
		robo.keyRelease(KeyEvent.VK_CONTROL);
		robo.keyRelease(KeyEvent.VK_V);
		robo.keyPress(KeyEvent.VK_ENTER);
		robo.keyRelease(KeyEvent.VK_ENTER);
	}

	public static void main(String[] args) throws AWTException {

		FileUpload fileupload=new FileUpload();
		//fileupload.fileUploadsendkeys();
		fileupload.fileuploadforRobotClass();
	}

}
