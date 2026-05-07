package com.mycompany.app.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Home_Loggedin_Page {
	protected WebDriver driver;
    protected WebDriverWait wait;
	
    //Element locator
	@FindBy(xpath = "/html/body/header/div/div/div/div[2]/div/ul/li[10]/a/b")
	private WebElement login_name;
	
	// Constructor
	public Home_Loggedin_Page(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }
	
	//Page methods
	public String getLoginUser() {
		return login_name.getText();
	}
	
}
