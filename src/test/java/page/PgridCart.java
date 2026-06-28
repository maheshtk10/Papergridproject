package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PgridCart 
{
	WebDriver driver;
	
	@FindBy(xpath = "//a[contains(@class,'cart-item__name')]")
	WebElement productName;
	
	@FindBy(xpath = "//div[@class='product-option']")
	WebElement productPrice;
	
	@FindBy(xpath = "//dt[text()='Size:']/following-sibling::dd")
	WebElement productSize;
	
	@FindBy(xpath = "//dt[text()='Pages:']/following-sibling::dd")
	WebElement productPages;
	
	@FindBy(xpath = "//dd[normalize-space()='Unruled']")
	WebElement unruled;
	
	@FindBy(id = "Quantity-1")
	WebElement quantity;
	
	@FindBy(xpath = "//span[contains(@class,'price--end')]")
	WebElement totalPrice;
	
	@FindBy(id="checkout")
	WebElement checkoutbutton;
	
	public PgridCart(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public String getProductName() 
	{
	    return productName.getText();
	}
	
	public String getProductPrice() 
	{
	    return productPrice.getText();
	}
	
	public String getProductSize()
	{
	    return productSize.getText();
	}
	
	public String getProductPages() 
	{
	    return productPages.getText();
	}
	
	public String getUnruledText() 
	{
	    return unruled.getText();
	}
	
	public String getQuantity() 
	{
	    return quantity.getAttribute("value");
	}
	
	public String getTotalPrice() 
	{
	    return totalPrice.getText().trim();
	}
	
	public void clickCheckout()
	{
		checkoutbutton.click();
	}

	 
}
