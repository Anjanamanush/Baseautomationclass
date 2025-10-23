package automation;

public class BrowserCommands extends Base{
	
	public void browserCommands()
	{
		String title=driver.getTitle();// getTtile is a String method
		System.out.println(title);
		String currenturl=driver.getCurrentUrl();
		System.out.println(currenturl);
		String pagesource=driver.getPageSource();//get source code
		System.out.println(pagesource);
	}

	public static void main(String[] args) {
		
		BrowserCommands browsercmnd= new BrowserCommands();
		browsercmnd.initializeBrowser();
		browsercmnd.browserCommands();

	}

}
