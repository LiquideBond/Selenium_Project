package selenium_basics;

import java.sql.Driver;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import navigationDashboard.NavigateToList;

public class CommonSeleniumCommands {

	WebDriver driver;
	String browser = "chrome";
	NavigateToList nav;

	public static void main(String[] args) {
		CommonSeleniumCommands bsc = new CommonSeleniumCommands();
		bsc.launchBrowser("https://cams-exim.com/admin");
	}

	public void launchBrowser(String url) {
		nav = new NavigateToList();

		if (browser.equals("chrome")) {
			
			driver = new ChromeDriver();

		} else if (browser.equals("firefox")) {
			
			driver = new FirefoxDriver();
		} else if (browser.equals("edge")) {
		
			driver = new EdgeDriver();
		}
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));


		WebElement ele = driver.findElement(By.id("email"));
		ele.sendKeys("admin@blitznet.com");
		ele = driver.findElement(By.id("password"));
		ele.sendKeys("blitz@admin");
		ele = driver.findElement(By.id("supplierLogInBtn"));
		ele.click();
		nav.selectEnglishLanguage(driver, "EN");
		nav.goToRfqList(driver);
		nav.readTable(driver);
		driver.findElement(By.id("dropdownMenuButton1")).click();
		WaitUtils.setImplicitWait(driver);
		driver.findElement(By.xpath("//a[@data-export='rfq']")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='modal version2']")));
		ExcelRead er = new ExcelRead();
		er.getRFQCount();

        nav.goToQuoteList(driver);
		driver.findElement(By.xpath("//button[normalize-space()='Export']")).click();
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='modal version2']")));
		er.getQuoteTViewCount();
		driver.findElement(By.xpath("//button[normalize-space()='Switch To Table View']")).click();  // click on table view
		nav.goToQuoteList(driver); // download the quote file
		driver.findElement(By.xpath("//button[normalize-space()='Export']")).click();
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='modal version2']")));
		er.getQuoteTViewCount();
		er.getQuoteCountNew();

		nav.goToOrderList(driver);
		driver.findElement(By.xpath("//span[normalize-space()='Orders']")).click(); // click on Orders menu dropdown
		driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[1]/nav[1]/ul[1]/li[11]/div[1]/ul[1]/li[1]/a[1]")).click(); // click on Orders List menu
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[@class='btn btn-warning btn-sm ms-1']"))); // wait till export button visible
		driver.findElement(By.xpath("//a[@class='btn btn-warning btn-sm ms-1']")).click(); // click on export button
		driver.findElement(By.xpath("//input[@id='exportCheckboxInputSelectAll']")).click(); // select all check box
		driver.findElement(By.xpath("//h5[@id='offcanvasRightLabel']")).click();
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='modal version2']"))); // wait till loader is movement
		er.getOrdersCount();
	    er.getOrdersCountNew();



		driver.close();
	}
	

}
