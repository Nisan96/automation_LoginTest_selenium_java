package com.mycompany.app.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	protected WebDriver driver;
    protected WebDriverWait wait;
    
    //Element Locators
    @FindBy(xpath = "/html/body/header/div/div/div/div[1]/div/a/img")
    private WebElement automationExercise_logo;
    
    @FindBy(xpath = "/html/body/header/div/div/div/div[2]/div/ul/li[4]/a")
    private WebElement login_btn;
    
   // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }
    
    // Page methods
    public void navigateTo() {
        driver.get("https://automationexercise.com/");
        wait.until(ExpectedConditions.titleContains("Automation Exercise"));
    }
    
    public String getPageTitle() {
    	return driver.getTitle();
    }
    
    public LoginPage clickbtn() {
    	login_btn.click();
    	return new LoginPage(driver);
    }
    
    public Boolean Logo_appearance() {
    	return automationExercise_logo.isDisplayed();
    }
    
}

