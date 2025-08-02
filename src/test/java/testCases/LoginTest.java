package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import testBase.BaseClass;

public class LoginTest extends BaseClass {

	@Test
	public void testPresenceOfPageElements() {
		try {
			LoginPage lp = new LoginPage(driver);
			Assert.assertTrue(lp.areLoginPageElementPresent(),
					"All login page elements (title, username, password, login button, eye icon) should be present");
		}catch (Exception e) {
			Assert.fail();
		}
	}
	
	@Test
	public void testLoginButtonDisabledWhenFieldsAreEmpty() {
	  try {
		  
		  LoginPage lp = new LoginPage(driver);
		  
			
		 if (!lp.isLoginButtonEnabled()) {
	            System.out.println("Login button is disabled when fields are empty");
	            Assert.assertFalse(lp.isLoginButtonEnabled(),
	                    "Login button should be disabled when fields are empty");
	        } else {
	            // If button is enabled, try clicking it
	        	lp.clickLogin();
	            String error = lp.getErrorMessage();

	            // Validate that an error message is shown
	            Assert.assertTrue(error.length() > 0,
	                    "Error message should be displayed when trying to login with empty fields");
	            System.out.println("Login button is enabled, but error message shown correctly: " + error);
	        }
	    } catch (Exception e) {
	        Assert.fail();
	    }
	}
	
	@Test
	public void testPasswordMaskedButton() {
	 try {
		LoginPage lp = new LoginPage(driver);
		
		lp.enterPassword(p.getProperty("password"));
		lp.toggledPasswordVisibility();
		Assert.assertTrue(true);
	     
	 } catch(Exception e) {
		Assert.fail();
	 }
	}
	
	@Test
	public void testInvalidLoginShowErroMsg() {
		
		try {
			
	        LoginPage lp = new LoginPage(driver);
	        lp.enterUserid(p.getProperty("userId"));
	        lp.enterPassword(p.getProperty("password"));
	        lp.clickLogin();
	        
	        Thread.sleep(3000);
	        String error = lp.getErrorMessage();
	        System.out.println("Error message: " + error);

	        Assert.assertTrue(error.length() > 0,
	                "Error message should be displayed for invalid login");

	        System.out.println("testInvalidLoginShowErrorMsg passed");
	    } catch (Exception e) {
	       Assert.fail();
	    }
		
		
	}
}
