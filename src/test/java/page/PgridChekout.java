package page;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PgridChekout 
{
	
   WebDriver driver;
   
   @FindBy(name = "firstName")
   WebElement firstName;

   @FindBy(name = "lastName")
   WebElement lastName;

   @FindBy(name = "address1")
   WebElement address;

   @FindBy(name = "address2")
   WebElement apartment;

   @FindBy(name = "city")
   WebElement city;

   @FindBy(name = "postalCode")
   WebElement pinCode;

   @FindBy(name = "phone")
   WebElement phone;
   
   @FindBy(xpath = "//label[@for='billing_address_selector-shipping_address']")
   WebElement sameAsShipping;
   
   @FindBy(id = "checkout-pay-button")
   WebElement payNowButton;
   
   
   public PgridChekout(WebDriver driver) 
   {
	   this.driver=driver;
		PageFactory.initElements(driver, this);
    }
   
   public void enterShippingDetails() 
   {

	    firstName.sendKeys("Rajeev");
	    lastName.sendKeys("K");
	    address.sendKeys("MG Road");
	    apartment.sendKeys("Near Bus Stand");
	    city.sendKeys("Kochi");
	    pinCode.sendKeys("682001");
	    phone.sendKeys("9876543210");
	}
   
   public void selectSameAsShipping() 
   {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(sameAsShipping));

	    sameAsShipping.click();

	    //System.out.println("Same as Shipping Address selected successfully.");
	}
   
   public boolean isPayNowButtonEnabled() 
   {
	    return payNowButton.isDisplayed() && payNowButton.isEnabled();
	}
   
   
   


}
