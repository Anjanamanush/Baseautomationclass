package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop extends Base {
	
	public void dragAndDrop()
	{
		driver.navigate().to("https://selenium.qabible.in/drag-drop.php");	
		WebElement draggable_1=driver.findElement(By.xpath("//span[text()='Draggable n°1']"));
		Actions actions_drag=new Actions(driver);
		actions_drag.moveToElement(draggable_1).click();//which field should be moved.so first mouse hover and click
		actions_drag.doubleClick(draggable_1).perform();
		WebElement drop=driver.findElement(By.id("mydropzone"));//location where to drop
		actions_drag.dragAndDrop(draggable_1, drop).build().perform();//build() is to execute the action
		WebElement draggable_2=driver.findElement(By.xpath("//span[text()='Draggable n°2']"));//next field to drag and drop
		actions_drag.dragAndDrop(draggable_2, drop).build().perform();
		}

	public static void main(String[] args) {
		DragAndDrop drag_and_drop=new DragAndDrop();
		drag_and_drop.initializeBrowser();
		drag_and_drop.dragAndDrop();

	}

}
