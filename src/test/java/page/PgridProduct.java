package page;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PgridProduct 
{
	WebDriver driver;
	
	@FindBy(xpath = "//*[@class='product__title']/h1")
	WebElement productName;
	
	@FindBy(name = "options[Size]")
	WebElement sizeDropdown;
	
	@FindBy(name = "options[Ruling]")
	WebElement rulingDropdown;
	
	@FindBy(name = "plus")
	WebElement plusButton;
	
	@FindBy(name = "quantity")
	WebElement quantityTextBox;
	
	@FindBy(name = "add")
	WebElement addToCartButton;
	
	@FindBy(id = "cart-notification-button")
	WebElement viewMyCartButton;
	
	
	public PgridProduct(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public String getProductName() 
	{
	    return productName.getText();
	}
	
	public void selectSize(String size) 
	{
	    Select select = new Select(sizeDropdown);
	    select.selectByVisibleText("Cut - 27.2 x 16.7 cm");
	}
	
	public String getSelectedSize() 
	{
        Select select = new Select(sizeDropdown);
        return select.getFirstSelectedOption().getText();
    }
	
	public void selectRuling(String ruling) 
	{
	    Select select = new Select(rulingDropdown);
	    select.selectByVisibleText(ruling);
	}

	public String getSelectedRuling() 
	{
	    Select select = new Select(rulingDropdown);
	    return select.getFirstSelectedOption().getText();
	}
	
	public void increaseQuantity() 
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(plusButton));
	    plusButton.click();
	}
	
	public String getQuantity() 
	{
	    return quantityTextBox.getAttribute("value");
	}
	
	public void clickAddToCart() 
	{
	    addToCartButton.click();
	}
	
	public void clickViewMyCart() {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    wait.until(ExpectedConditions.elementToBeClickable(viewMyCartButton));

	    viewMyCartButton.click();
	}

}
