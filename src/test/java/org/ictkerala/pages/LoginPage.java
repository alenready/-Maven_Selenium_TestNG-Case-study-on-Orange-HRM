package org.ictkerala.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {

	
	
	
	    private WebDriver driver;

	    // Locators
	    private By usernameLocator = By.name("username");
	    private By passwordLocator = By.name("password");
	    // Use XPath containing the specific class to avoid By.className multiple classes issue
	    private By loginBtnLocator = By.xpath("//button[@type='submit' and contains(@class,'orangehrm-login-button')]");
	    private By profileImgLocator = By.cssSelector("img.oxd-userdropdown-img");
	    private By logoutLinkLocator = By.xpath("//a[@href='/web/index.php/auth/logout' and contains(@class,'oxd-userdropdown-link')]");

	    public LoginPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void enterUsername(String username) {
	        WebElement u = driver.findElement(usernameLocator);
	        u.clear();
	        u.sendKeys(username);
	    }

	    public void enterPassword(String pwd) {
	        WebElement p = driver.findElement(passwordLocator);
	        p.clear();
	        p.sendKeys(pwd);
	    }

	    public void clickLogin() {
	        driver.findElement(loginBtnLocator).click();
	    }

	    // Click profile and logout
	    public void clickProfileImage() {
	        driver.findElement(profileImgLocator).click();
	    }

	    public void clickLogout() {
	        driver.findElement(logoutLinkLocator).click();
	    }
	}

	
	
	
	
	

