package test_script;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class BeforeandAfterAnnotations {
  @Test
  public void print() {
	  System.out.println("Print Method");
  }
  @Test
  public void read()
  {
	  System.out.println("this is read method");
  }
  @BeforeMethod
  public void beforeMethod() //execute before the test method.forst method to execute
  {
	  System.out.println("This is Before Method");
  }

  @AfterMethod
  public void afterMethod() //execute after all the methods
  {
	  System.out.println("This is After Method");
  }

}
