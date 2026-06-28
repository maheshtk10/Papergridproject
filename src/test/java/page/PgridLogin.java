package page;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PgridLogin
{
	WebDriver driver;
	@FindBy(css = "a.header__icon.header__icon--account")
	WebElement accountIcon;
	
	public PgridLogin(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void clickAccountIcon()
	{
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    wait.until(ExpectedConditions.elementToBeClickable(accountIcon));

	    accountIcon.click();

	    System.out.println("Clicked on Account Icon");
	}

}
