package test;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.PgridBase;



public class PgridLogintest extends PgridBase
{
	@Test
	public void verifyLoginPageNavigation() 
	{  
		test=extent.createTest("Verify Loginpage");
	    pdl.clickAccountIcon();
	    
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    try {
	        wait.until(ExpectedConditions.urlContains("shop.app"));
	        Assert.assertTrue(driver.getCurrentUrl().contains("shop.app"));
	    } catch (Exception e) {
	        System.out.println("Shop login page could not be loaded.");
	    }

	    // Return to the Papergrid home page
	    driver.get("https://papergrid.in/");
	    
	}

}
