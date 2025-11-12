package org.ictkerala.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class Base {

	

	    protected WebDriver driver;

	    public void initDriver() {
	       
	       WebDriver driver = new ChromeDriver();

	        	        driver.manage().window().maximize();

		        
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    }

	    public void quitDriver() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}


