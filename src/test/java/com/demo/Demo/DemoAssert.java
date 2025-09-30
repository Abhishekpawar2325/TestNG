package com.demo.Demo;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

public class DemoAssert {
  @Test
  public void f() {
  }
  
  @Test
  public void DemoAssert1() {
	  System.out.println("Test started...");
	  
	  //Hard assertion
	  assertEquals("Hello", "Hello");
	  System.out.println("First assertion passed");
	  
	  assertTrue(5>2);
	  System.out.println("Second assertion passed");
	  
	  assertEquals(10,20);
	  System.out.println("This line will NOT execute");
	  
	  assertTrue(7>2);
	  System.out.println("Second assertion passed");
  }
}
