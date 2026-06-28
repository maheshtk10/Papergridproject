package base;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import page.PgridCart;
import page.PgridChekout;
import page.PgridHome;
import page.PgridLogin;
import page.PgridProduct;



public class PgridBase 
{
	public static WebDriver driver;
	public PgridLogin pdl ;
	public PgridHome pdh;
	public PgridProduct pdp;
	public PgridCart pcp;
	public PgridChekout pch;
	
	public static ExtentSparkReporter reporter;
	   public static ExtentTest test;
	   public static ExtentReports extent;
	
	@BeforeTest
	
	public void setup()
	
	{
		
		reporter=new ExtentSparkReporter("./Reports/papergridreport.html");
		reporter.config().setDocumentTitle("AutomationReport");
		reporter.config().setReportName("FunctionalTest");
		reporter.config().setTheme(Theme.STANDARD);
		extent=new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("hostname", "localhost");
		extent.setSystemInfo("os", "windows11");
		extent.setSystemInfo("Testername", "mahesh");
		extent.setSystemInfo("Browser name", "chrome");
		
		driver = new ChromeDriver(); 
		driver.get("https://papergrid.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
	}
	
	@BeforeMethod
	public void mthd()
	{
		 pdl= new PgridLogin(driver);
		pdh=new PgridHome(driver);
		pdp=new PgridProduct(driver);
		pcp=new PgridCart(driver);
		pch=new PgridChekout(driver);
	}
	
	@AfterTest
	public void teardown()
	{
		extent.flush();
	}
	
	@AfterMethod
	public void browserclose(ITestResult result)throws IOException
	{
		if(result.getStatus()==ITestResult.FAILURE)
		{
			test.log(Status.FAIL,"test case failed is"+result.getName());
			test.log(Status.FAIL, "test case failed is"+result.getThrowable());
		}
		else if(result.getStatus()==ITestResult.SKIP)
		{
			test.log(Status.SKIP, "test case skipped is"+result.getName());
		}
		else if(result.getStatus()==ITestResult.SUCCESS)
		{
			test.log(Status.PASS, "test case passed is"+result.getName());
		}
		
	}

}
