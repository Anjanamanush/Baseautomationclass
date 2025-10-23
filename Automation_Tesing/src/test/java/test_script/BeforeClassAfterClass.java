package test_script;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

public class BeforeClassAfterClass {
  @Test
  public void print() 
  {
	  System.out.println("This is print method");
  }
  @Test
  public void show() 
  {
	  System.out.println("This is show method");
  }
  @BeforeMethod
  public void beforeMethod() 
  {
	  System.out.println("This is Before method");
  }

  @AfterMethod
  public void afterMethod() 
  {
	  System.out.println("This is After method");
  }

  @BeforeClass
  public void beforeClass() 
  {
	  System.out.println("This is Before Class");
  }

  @AfterClass
  public void afterClass() 
  {
	  System.out.println("This is After Class");
  }

}
