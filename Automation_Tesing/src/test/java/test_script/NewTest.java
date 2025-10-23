package test_script;

import org.testng.annotations.Test;

public class NewTest {
  @Test(priority = 1)//to set priority use (priority = 1)
  public void sampleTest() {
	  System.out.println("Hello World");
  }
  @Test(priority = 2)
  public void read()
  {
	  System.out.println("Anjana");
  }
}
