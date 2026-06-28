package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.PgridBase;

public class PgridProducttest extends PgridBase
{
	
	@Test(priority = 14)
	public void verifyProductName() 
	{
		test=extent.createTest("Verify product name");
	    String expected = "Notebook";
	    String actual = pdp.getProductName();

	    Assert.assertEquals(actual, expected, "Product name does not match");
	}
	
	@Test(priority=15)
	public void verifyCutSizeSelection() 
	{
		test=extent.createTest("Verify product selection");
	    pdp.selectSize("Cut - 27.2 x 16.7 cm");

	    Assert.assertEquals
	    (
	        pdp.getSelectedSize(),
	        "Cut - 27.2 x 16.7 cm"
	    );
	}
	
	@Test(priority=16)
	public void verifyRulingSelection() 
	{
		test=extent.createTest("Selection of ruled section");
	    pdp.selectRuling("Unruled");

	    Assert.assertEquals(pdp.getSelectedRuling(), "Unruled");
	}
	
	@Test(priority = 17)
	public void verifyQuantityIncrease() 
	{
		test=extent.createTest("Verify Quantity of product");
	    pdp.increaseQuantity();

	    Assert.assertEquals(pdp.getQuantity(), "2");
	}
	
	@Test(priority=18)
	public void verifyAddToCart()
	{
		test=extent.createTest("verify add to cart button clickable");
	    pdp.clickAddToCart();
	}
	@Test(priority=19)
	public void verifyViewMyCart() 
	{
		test=extent.createTest("verify view my cart ");
	    pdp.clickViewMyCart();   
	    Assert.assertTrue(driver.getCurrentUrl().contains("cart"));
	}
	

}
