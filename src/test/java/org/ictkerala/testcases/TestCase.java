package org.ictkerala.testcases;
import org.ictkerala.base.Base;
import org.ictkerala.pages.LoginPage;
import org.ictkerala.util.ConfigReader;
import org.ictkerala.util.ExcelReader;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import java.util.Iterator;
import java.util.Set;

	
	public class TestCase extends Base {

	    private LoginPage loginPage;
	    private ConfigReader config;
	    private ExcelReader excel;

	    @BeforeClass
	    public void setup() {
	        // Initialize browser
	        initDriver();                                  
	        loginPage = new LoginPage(driver);
	        config = new ConfigReader();                  
	        excel = new ExcelReader("src/test/resources/credentials.xlsx"); 
	    }

	    @Test
	    public void loginSwitchWindowAndLogout() throws InterruptedException {
	        // Step 1: Read config and credentials
	        String url = config.getUrl();                  // get URL from properties
	        String[] creds = excel.readCredentials();      // read [username, password] from Excel
	        String username = creds[0];
	        String password = creds[1];

	        // Step 2: Open URL
			 driver = new ChromeDriver();
	        driver.get(url);                               // load login page
	        Thread.sleep(1500);                            // small pause so page loads. Use waits in production.

	        // Step 3: Login
	        loginPage.enterUsername(username);            
	        loginPage.enterPassword(password);            
	        loginPage.clickLogin();                       

	        // Step 4: Wait for dashboard to load 
	        Thread.sleep(3000);                          

	        // Dashboard URL : https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index
	        // Leave URL we want to open in a new window:
	        String leaveUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/leave/viewLeaveList";

	        // Step 5: Open Leave page in a new window (so we have multiple windows to switch)
	        ((JavascriptExecutor) driver).executeScript("window.open(arguments[0])", leaveUrl);

	        // Step 6: Switch to the new window using window handles
	        String originalWindow = driver.getWindowHandle();
	        Set<String> handles = driver.getWindowHandles();

	        // iterate and switch to the handle that's not the original
	        for (String handle : handles) {
	            if (!handle.equals(originalWindow)) {
	                driver.switchTo().window(handle);
	                break;
	            }
	        }

	        // Now driver is on the Leave page window. Wait a bit.
	        Thread.sleep(2000);

	        // Step 7: Switch back to the dashboard window
	        driver.switchTo().window(originalWindow);
	        Thread.sleep(1000);

	        // Step 8: Logout flow - click profile image then Logout link
	        loginPage.clickProfileImage();
	        Thread.sleep(1000);
	        loginPage.clickLogout();

	        // optional: wait a bit to observe logout
	        Thread.sleep(2000);
	    }

	    @AfterClass
	    public void tearDown() {
	        quitDriver();
	    }
	}

	
	
	

