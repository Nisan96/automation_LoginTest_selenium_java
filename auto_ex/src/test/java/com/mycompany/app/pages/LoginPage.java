package com.mycompany.app.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	protected WebDriver driver;
    protected WebDriverWait wait;
    
    //Elements Locator
    @FindBy(xpath = "/html/body/section/div/div/div[1]/div/form/input[2]")
    private WebElement email;
    
    @FindBy(xpath = "/html/body/section/div/div/div[1]/div/form/input[3]")
    private WebElement password;
    
    @FindBy(xpath = "/html/body/section/div/div/div[1]/div/form/button")
    private WebElement loginButton;
    
    @FindBy(xpath = "//*[@id=\"form\"]/div/div/div[1]/div/form/p")
    private WebElement errorMsg;
    
    //Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }
    
    //Page methods
    public String getPageTitle() {
    	return driver.getTitle();
    }
    
    public void enterLoginCreds(String Email, String Password) {
    	// enter email
    	wait.until(ExpectedConditions.elementToBeClickable(email));
        email.clear();
        email.sendKeys(Email);
        // enter password
        wait.until(ExpectedConditions.elementToBeClickable(password));
        password.clear();
        password.sendKeys(Password);
    }
    
    public String getErrorMsg() {
    	wait.until(ExpectedConditions.visibilityOf(errorMsg));
    	return errorMsg.getText();
    }
    
    public Home_Loggedin_Page clickbtn() {
    	loginButton.click();
    	return new Home_Loggedin_Page(driver);
    } 

}
