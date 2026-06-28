package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.PgridBase;

public class PgridCarttest extends PgridBase
{

	@Test(priority=20)
	public void verifyProductName() 
	{
		test=extent.createTest("Verify product name");
	    Assert.assertEquals(pcp.getProductName(), "Notebook");
	}
	
	@Test(priority=21)
	public void verifyProductPrice()
	{
		test=extent.createTest("verify product price");
	    Assert.assertEquals(pcp.getProductPrice(), "Rs. 220.00");
	}
	@Test(priority=22)
	
	public void verifyProductSize() 
	{
		test=extent.createTest("verify product size");
	    Assert.assertEquals(pcp.getProductSize(), "Cut - 27.2 x 16.7 cm");
	}
	@Test(priority=23)
	public void verifyProductPages() 
	{

		test=extent.createTest("verify product pages");
	    Assert.assertEquals(pcp.getProductPages(),"160 Pages - Pack of 6");
	}
	@Test(priority=24)
	public void verifyUnruled() 
	{
		test=extent.createTest("verifying ruled or unruled");
	    Assert.assertEquals(pcp.getUnruledText(), "Unruled");
    
	}
	@Test(priority=25)
	public void verifyQuantity() 
	{
		test=extent.createTest("Ensure the Quantity");
	    String actualQuantity = pcp.getQuantity();

	    Assert.assertEquals(actualQuantity, "2");

	    System.out.println("Selected quantity verified successfully.");
	}
	
	@Test(priority=26)
	public void verifyTotalPrice() 
	{
		test=extent.createTest("Verify total price");
	    String actualPrice = pcp.getTotalPrice();

	    Assert.assertEquals(actualPrice, "Rs. 440.00");

	    System.out.println("Total Price Verified Successfully");
	}
	@Test(priority=27)
	public void verifyCheckoutButton() 
	{
		test=extent.createTest("Verify chekoutbutton clickable");
	    pcp.clickCheckout();

	    Assert.assertTrue(driver.getCurrentUrl().contains("checkouts")
	            || driver.getCurrentUrl().contains("checkout"));

	    System.out.println("Navigated to Checkout Page Successfully.");
	}
}
