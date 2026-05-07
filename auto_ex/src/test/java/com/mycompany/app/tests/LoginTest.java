package com.mycompany.app.tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.mycompany.app.base.BaseTest;
import com.mycompany.app.pages.HomePage;
import com.mycompany.app.pages.Home_Loggedin_Page;
import com.mycompany.app.pages.LoginPage;


public class LoginTest extends BaseTest {
		
		private static final Logger log = LogManager.getLogger(LoginTest.class);
		
		@Test(priority = 1, groups = "validLogin", description = "Test Login with both valid credentials")
	    public void login_both_valid() {
			String testName = "login_both_valid";
			
			// Create Home page objects
	        HomePage home = new HomePage(driver);
	        home.navigateTo();
	        
	        // verify Home page title
	        try {
	            Assert.assertEquals(home.getPageTitle(),"Automation Exercise", "Home page Title mismatch");
	            takeScreenshot(testName);
	        } 
	        catch (AssertionError e) {
	            // Custom failure handling
	            takeScreenshot(testName);
	            log.error("Assertion failed: {}", e.getMessage());
	            throw e; // Re-throw to make test fail (optional)
	        }
	        
	        // verify homepage logo
	        try {
	            Assert.assertEquals(home.Logo_appearance(), true, "Home page Logo mismatch");
	            takeScreenshot(testName);
	        } 
	        catch (AssertionError e) {
	            // Custom failure handling
	            takeScreenshot(testName);
	            log.error("Assertion failed: {}", e.getMessage());
	            throw e; // Re-throw to make test fail (optional)
	        }
	        log.info("✓ Home page loaded");
	        
	        // click login button in homeoage and creating loginpage object
	        LoginPage login = home.clickbtn();  //new LoginPage(driver);
	        
	        // verify login page loaded
	        try {
	            Assert.assertEquals(login.getPageTitle(),"Automation Exercise - Signup / Login", "Login page Title mismatch");
	        } 
	        catch (AssertionError e) {
	            // Custom failure handling
	        	takeScreenshot(testName);
	            //System.out.println("Assertion failed: " + e.getMessage());
	            log.error("Assertion failed: {}", e.getMessage());
	            throw e; // Re-throw to make test fail (optional)
	        }
	        takeScreenshot(testName);
	        log.info("✓ Login page loaded");
	        
	        // enter credentials
	        login.enterLoginCreds("ashrafnisan94@gmail.com","12345678");
	        // click on login button and creating Home_Loggedin_Page object
	        Home_Loggedin_Page logged_in = login.clickbtn();
	        
	        // verify login username shown successfully
	        try {
	            Assert.assertEquals(logged_in.getLoginUser(),"ashraf nayan", "user login unsuccessfull");
	            takeScreenshot(testName);
	        } 
	        catch (AssertionError e) {
	            // Custom failure handling
	        	//takeScreenshot(testName);
	            //System.out.println("Assertion failed: " + e.getMessage());
	            log.error("Assertion failed: {}", e.getMessage());
	            throw e; // Re-throw to make test fail (optional)
	        }
	        takeScreenshot(testName);
	        log.info("✓ home page after login loaded");
			
		}
		
		@Test(priority = 1, description = "Test Login with locked out username credentials")
	    public void login_locked_user() {
			
		}
		
		@Test(priority = 1, description = "Test Login with username: problem_user")
	    public void login_problem_user() {
			
		}
		
		@Test(priority = 1, description = "Test Login with performane glitch credentials")
	    public void login_glitch_user() {
			
		}
		
		@Test(priority = 1, description = "Test Login with username: error_user")
	    public void login_error_user() {
			
		}
		
		@Test(priority = 1, description = "Test Login with username: visual_user")
	    public void login_visual_user() {
			
		}
		
		@Test(priority = 1, description = "Test Login with both invalid credentials")
	    public void login_both_invalid() {
			
		}
		
		@Test(priority = 1, groups = "invalidEmail", description = "Test Login with single invalid credentials")
	    public void login_invalid_Email() {
			
            String testName = "login_invalid_email";
			
			// Create Home page objects
	        HomePage home = new HomePage(driver);
	        home.navigateTo();
	        
	        // verify Home page title
	        try {
	            Assert.assertEquals(home.getPageTitle(),"Automation Exercise", "Home page Title mismatch");
	            takeScreenshot(testName);
	        } 
	        catch (AssertionError e) {
	            // Custom failure handling
	            takeScreenshot(testName);
	            log.error("Assertion failed: {}", e.getMessage());
	            throw e; // Re-throw to make test fail (optional)
	        }
	        
	        // verify homepage logo
	        try {
	            Assert.assertEquals(home.Logo_appearance(), true , "Home page Logo mismatch");
	            takeScreenshot(testName);
	        } 
	        catch (AssertionError e) {
	            // Custom failure handling
	            takeScreenshot(testName);
	            log.error("Assertion failed: {}", e.getMessage());
	            throw e; // Re-throw to make test fail (optional)
	        }
	        log.info("✓ Home page loaded");
	        
	        // click login button in homeoage and creating loginpage object
	        LoginPage login = home.clickbtn();  //new LoginPage(driver);
	        
	        // verify login page loaded
	        try {
	            Assert.assertEquals(login.getPageTitle(),"Automation Exercise - Signup / Login", "Login page Title mismatch");
	        } 
	        catch (AssertionError e) {
	            // Custom failure handling
	        	takeScreenshot(testName);
	            //System.out.println("Assertion failed: " + e.getMessage());
	            log.error("Assertion failed: {}", e.getMessage());
	            throw e; // Re-throw to make test fail (optional)
	        }
	        takeScreenshot(testName);
	        log.info("✓ Login page loaded");
	        
	        // enter credentials
	        login.enterLoginCreds("ashrad89@sdffddg.com","12345678");
	        // click on login button and creating Home_Loggedin_Page object
	        login.clickbtn();
	        
	        // verify login username shown successfully
	        try {
	            Assert.assertEquals(login.getErrorMsg(),"Your email or password is incorrect!", "invalid email test fail");
	            //takeScreenshot(testName);
	        } 
	        catch (AssertionError e) {
	            // Custom failure handling
	        	//takeScreenshot(testName);
	            //System.out.println("Assertion failed: " + e.getMessage());
	            log.error("Assertion failed: {}", e.getMessage());
	            throw e; // Re-throw to make test fail (optional)
	        }
	        takeScreenshot(testName);
	        log.info("✓ invalid email test Pass");
			
		}
		
		@Test(priority = 1, description = "Test Login with single invalid credentials")
	    public void login_invalid_password() {
			
		}

}
