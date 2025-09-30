package com.demo.Demo;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

public class NewTest {
  @Test
  public void f() {
  }
  
  private App a= new App();
  
  @Test
  void testSum() {
	  int exres=9;
	  int acres=a.dosum(3, 3, 3);
	  assertEquals(exres, acres);
  }
  
  @Test
  void testSub() {
	  int exres=4;
	  int acres=a.dosub(10, 3, 3);
	  assertEquals(exres, acres);
  }
}
