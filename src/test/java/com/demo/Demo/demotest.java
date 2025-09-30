package com.demo.Demo;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class demotest {
	@BeforeTest
	public void test1() {
		System.out.println("before every test...");
	}
	@AfterTest
	public void test2() {
		System.out.println("after every test...");
	}
	@Test(priority=1,description="this is b login test")
	public void blogin() {
		System.out.println("b login successful...");
	}
	@Test(priority=2,description="this is a login test")
	public void alogin() {
		System.out.println("a login successful...");
	}
	@BeforeMethod
	public void DBConnected() {
		System.out.println("database connected...");

	}
	@AfterMethod
	public void DBDisconnected() {
		System.out.println("database disconnected...");

	}
  @Test
  public void f() {
  }
}
