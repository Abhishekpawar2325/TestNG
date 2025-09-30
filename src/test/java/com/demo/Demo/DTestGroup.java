package com.demo.Demo;

import org.testng.annotations.Test;

public class DTestGroup {
	@Test(priority=1,groups="first")
	public void blogin() {
		System.out.println("b login successful...");
	}
	
	@Test(priority=1,groups="two")
	public void alogin() {
		System.out.println("a login successful...");
	}
	
	@Test(priority=1,groups="first")
	public void clogin() {
		System.out.println("c login successful...");
	}
	
	@Test(priority=1,groups="two")
	public void dlogin() {
		System.out.println("d login successful...");
	}
	
	@Test(priority=1,groups="first")
	public void elogin() {
		System.out.println("e login successful...");
	}
	
	@Test(priority=1,groups="two")
	public void flogin() {
		System.out.println("flogin successful...");
	}
	
  @Test
  public void f() {
  }
}
