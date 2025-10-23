package automation;

public class NavigationCommands extends Base {
	
	public void navigationCommands()
	{
		driver.navigate().to("https://www.amazon.in/"); //navigate to another
		driver.navigate().back();//back to previous page
		driver.navigate().forward();//forward to next page
		driver.navigate().refresh(); // refresh the current page
	}

	public static void main(String[] args) {
		
		NavigationCommands navigatecmd=new NavigationCommands();
		navigatecmd.initializeBrowser();
		navigatecmd.navigationCommands();

	}

}
