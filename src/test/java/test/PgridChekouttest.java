package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.PgridBase;

public class PgridChekouttest extends PgridBase
{
@Test(priority=28)
public void verifyShippingDetails() 
{
	test=extent.createTest("Verify shipping details");
    pch.enterShippingDetails();

    System.out.println("Shipping details entered successfully.");
}

@Test(priority=29)
public void verifySameAsShipping()
{
	test=extent.createTest("Verifying the selection of shipping address");
    pch.selectSameAsShipping();
    System.out.println("Billing address set to Same as Shipping Address.");
}

@Test(priority=30)
public void verifyPayNowButton() 
{
	test=extent.createTest("Ensure the paynow button is enabled");
	Assert.assertTrue(pch.isPayNowButtonEnabled(),"Pay Now button is not enabled");
}
}
