package page;






import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;






public class PgridHome 
{
	WebDriver driver;
	
	@FindBy(xpath = "//img[contains(@alt,'Papergrid Industries')]")
	WebElement logo;
	
	
//	@FindBy(xpath="//a[@class='header__heading-link link link--text focus-inset']")
//	WebElement logoLink;
	
	@FindBy(xpath = "//span[text()='Home']")
	WebElement homeMenu;
	
	@FindBy(xpath = "//span[text()='About Us']")
	WebElement aboutUsMenu;

	@FindBy(xpath = "//span[text()='Catalogue']")
	WebElement catalogueMenu;

	@FindBy(xpath = "//span[text()='Track']")
	WebElement trackMenu;
	
	@FindBy(id = "cart-icon-bubble")
	WebElement cartIcon;
	
	//@FindBy(xpath = "//*[@id=\"shopify-section-template--15251314114604__cart-items\"]/cart-items/div[2]/h1")
	//WebElement emptyCartMessage;
	
	//@FindBy(xpath = "//a[@href='/' and .//span[text()='Home']]")
	//WebElement homeMenuicon;
	
	//@FindBy(xpath = "//a[.//span[text()='About Us']]")
	//WebElement aboutUsMenuicon;
	
	//@FindBy(xpath = "//a[.//span[text()='Catalogue']]")
	//WebElement catalogueMenuicon;
	
	

	@FindBy(xpath = "//a[contains(@href,'variant=41109805105196')]")
	WebElement a4Notebook;
	
	public PgridHome(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public boolean isLogoDisplayed() 
	{
	    return logo.isDisplayed();
	}
	
	
//	public void clickLogo() 
//	{
//	    logoLink.click();
//	}
	
	public boolean isHomeMenuDisplayed()
	{
	    return homeMenu.isDisplayed();
	}
	
	public boolean isAboutUsDisplayed() {
	    return aboutUsMenu.isDisplayed();
	}

	public boolean isCatalogueDisplayed() {
	    return catalogueMenu.isDisplayed();
	}

	public boolean isTrackDisplayed() {
	    return trackMenu.isDisplayed();
	}
	
	public boolean isCartIconDisplayed() 
	{

	    return cartIcon.isDisplayed();
	}
	
	public void clickHome() 
	{
	    homeMenu.click();
	}
	
	public void clickAboutUs() 
	{
	    aboutUsMenu.click();
	}
	
	public void clickCatalogue()
	{
	    catalogueMenu.click();
	}
	
	public void clickTrack()
	{
	    trackMenu.click();
	}
	
	public void clickCart() 
	{

	    cartIcon.click();
	}
	 //public boolean isEmptycartmessageDisplayed()
	 //{
		 

		// return emptyCartMessage.isDisplayed();
	 //}
	
	public void scrollToA4Notebook() 
	{
		
             Actions actions = new Actions(driver);
                actions.sendKeys(Keys.PAGE_DOWN);
	             // actions.sendKeys(Keys.PAGE_DOWN);
	             // actions.sendKeys(Keys.PAGE_DOWN);
	                 actions .perform();

	    }
	
	public void clickA4Notebook()
	{
	    a4Notebook.click();
	}
	
	
	
	
	
	
	
	    

	

}
