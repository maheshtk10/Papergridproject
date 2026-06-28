package test;

import java.time.Duration;


import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.PgridBase;

public class PgridHometest extends PgridBase
{
	
	@Test(priority = 1)
	public void verifyLogoDisplayed()
	{
		test=extent.createTest("Verify the Logo Displayed");

	    Assert.assertTrue(pdh.isLogoDisplayed(), "Papergrid logo is not displayed");

	    System.out.println("Papergrid logo is displayed successfully.");
	}
	
//	@Test
//	public void verifyLogoNavigation() {
//
//	    pdh.clickLogo();
//
//	    Assert.assertEquals(driver.getCurrentUrl(), "https://papergrid.in/");
//	}
	
	@Test(priority = 2)
	public void verifyHomeMenuDisplayed() 
	{
		test=extent.createTest("Verify Home menu Displayed");

	    Assert.assertTrue(pdh.isHomeMenuDisplayed(),
	            "Home menu is not displayed");

	    System.out.println("Home menu is displayed successfully.");
	}
	
	@Test(priority = 3)
	public void verifyAboutUsDisplayed()
	{
		test=extent.createTest("Verify about us Displayed");
		
		Assert.assertTrue(pdh.isAboutUsDisplayed(),
	            "Abou US is not displayed");

	    System.out.println("About Us is displayed successfully.");
	}
	
	@Test(priority = 4)
	
public void verifyCatalogueDisplayed()
{
		test=extent.createTest("Verify catalogue Diaplayed");
		Assert.assertTrue(pdh.isCatalogueDisplayed(),
	            "Catalogue is not displayed");

	    System.out.println("Catalogue is displayed successfully.");
}
	
	@Test(priority = 5)
	public void verifyTrackDisplayed()
	{
		test=extent.createTest("Verify Track displayed");
		Assert.assertTrue(pdh.isTrackDisplayed(),
	            "Track is not displayed");

	    System.out.println("Track is displayed successfully.");
	}
	
	
	@Test(priority = 6)
	
	public void verifyHomeNavigation() 
	{
		test=extent.createTest("Verify Home navigation");
	    pdh.clickHome();

	    Assert.assertEquals(driver.getCurrentUrl(), "https://papergrid.in/");
	}
	
	@Test(priority=7)
	public void verifyAboutUsNavigation() 
	{
		test=extent.createTest("Verify about us Navigation");
	    pdh.clickAboutUs();

	    Assert.assertTrue(driver.getCurrentUrl().contains("about"));
	    pdh.clickHome();
	}
	
	@Test(priority=8)
	public void verifyCatalogueNavigation() throws InterruptedException
	{
		test=extent.createTest("Verify catalogue Navigation");
		pdh.clickCatalogue();
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		    wait.until(ExpectedConditions.urlContains(".pdf"));

		    Thread.sleep(5000);  

		    driver.get("https://papergrid.in/");
	}
	
	@Test(priority=9)
	public void verifyTrackNavigation() throws InterruptedException
	{
		test=extent.createTest("Verfy Track Navigation");
		pdh.clickTrack();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
  
	    wait.until(ExpectedConditions.urlContains("shiprocket"));  

	          Thread.sleep(5000);   
	             driver.navigate().back();
	}
	@Test(priority=10)
	
	public void verifyCartIcon()
	{
		test=extent.createTest("Verify Cart icon displayed");
	    Assert.assertTrue(pdh.isCartIconDisplayed(),
	            "Cart icon is not displayed");

	    System.out.println("Cart icon is displayed.");
	}
	
	@Test(priority=11)
	public void verifyCartNavigation() throws InterruptedException 
	{
		test=extent.createTest("Verify cart navigation");

		pdh.clickCart();
		
	    Assert.assertTrue(driver.getCurrentUrl().contains("/cart"));

	    Thread.sleep(3000);   

	    driver.navigate().back();

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.urlToBe("https://papergrid.in/"));
	}
	
//	@Test(priority=12)
//	public void verifyEmptycardMessage()
//	{
//		Assert.assertTrue(pdh.isEmptycartmessageDisplayed(),
//	            "Emptycart message is not displayed");
//
//	    System.out.println("Empty cart message  is displayed successfully.");
//	
//	}
	
	@Test(priority = 12)
	public void verifyScroll()
	{
		test=extent.createTest("Verify scrolling ");

	    pdh.scrollToA4Notebook();
	  

	}
	
	
	
	@Test(priority = 13)
	public void clicka4notebook()
	{
		test=extent.createTest("clicking on product");
		pdh.clickA4Notebook();
	}

}
