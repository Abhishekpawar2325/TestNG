package com.demo.Demo;

import org.testng.annotations.Test;

import com.beust.jcommander.Parameters;

public class LoginTest {
  @Test
  public void f() {
  }
  
  @Test
  @Parameters({"username","password"})
  public void loginTest(String user, String pass) {
	  System.out.println("Logging in with usernamre: " + user + " and Password: "+ pass);
	  //Simulate login validation
	  if(user.equals("admin") && pass.equals("admin123")){
		  System.out.println("Login Successful!");
	  }else {
		  System.out.println("Login Failed!");
	  }
  }
}
