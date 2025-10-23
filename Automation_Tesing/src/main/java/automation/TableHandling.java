package automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TableHandling extends Base {
	
	public void readFullTableData()
	{
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		WebElement tabledata=driver.findElement(By.xpath("//table[@id='dtBasicExample']"));
		System.out.println(tabledata.getText());//read full table data and print on console
	}
	public void readSelectedRow()
	{
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		WebElement read_row=driver.findElement(By.xpath("//table[@id='dtBasicExample']/tbody/tr[3]"));
		System.out.println(read_row.getText());
	}
	public void readSingleCellData()
	{
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		WebElement read_single_celldata=driver.findElement(By.xpath("//table[@id='dtBasicExample']/tbody/tr[3]/td[4]"));
		System.out.println(read_single_celldata.getText());
	}
	public void readCoulmn_data()
	{
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		List<WebElement> readcol_data=driver.findElements(By.xpath("//table[@id='dtBasicExample']/tbody/tr/td[3]"));
		for(WebElement coldata:readcol_data)
		{
			System.out.println(coldata.getText());//reading full column data
		}
	}
	public void checkingValueInaField()
	{
		driver.navigate().to("https://selenium.qabible.in/table-pagination.php");
		String input="63";
		List<WebElement> checkvalue=driver.findElements(By.xpath("//table[@id='dtBasicExample']/tbody/tr/td[4]"));//locate the input in a particular column
		for(WebElement chekdata:checkvalue)//iterate to check the data
		{
			if(chekdata.getText().equals(input))//checking checking value matches to input
			{
				System.out.println(chekdata.getText());
			}	
		}
	}

	public static void main(String[] args) {
		TableHandling tablehandling= new TableHandling();
		tablehandling.initializeBrowser();
		tablehandling.readFullTableData();
		System.out.println("**********************************************************");
		tablehandling.readSelectedRow();
		System.out.println("**********************************************************");
		tablehandling.readSingleCellData();
		System.out.println("**********************************************************");
		tablehandling.readCoulmn_data();
		System.out.println("**********************************************************");
		tablehandling.checkingValueInaField();

	}

}
