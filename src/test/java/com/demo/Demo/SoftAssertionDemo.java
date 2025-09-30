package com.demo.Demo;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionDemo {
	
	@Test
	public void testSoftAssert() {
		SoftAssert softAssert = new SoftAssert();
		
		System.out.println("Test started...");
		
		softAssert.assertEquals("Hello", "Hi");//Fail but test continue
		System.out.println("First assertion checked");
		
		softAssert.assertTrue(5<2);//Fail but test continue 
		System.out.println("Second assertion checked");
		
		softAssert.assertEquals(10,10); // Pass
		System.out.println("Third assertion checked");
		
		//Important: Collect all failures
		softAssert.assertAll();
	}
 
}
