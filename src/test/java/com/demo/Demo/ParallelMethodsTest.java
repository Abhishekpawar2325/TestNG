package com.demo.Demo;

import org.testng.annotations.Test;

public class ParallelMethodsTest {
	@Test
	public void testOne() {
		System.out.println("Test One | Thread ID: "+""+Thread.currentThread().getID());
	}
	
	@Test
	public void testTwo() {
		System.out.println("Test Two | Thread ID: "+""+Thread.currentThread().getID());
	}
	
	@Test
	public void testThree() {
		System.out.println("Test Three | Thread ID: "+""+Thread.currentThread().getID());
	}
  @Test
  public void f() {
  }
}
