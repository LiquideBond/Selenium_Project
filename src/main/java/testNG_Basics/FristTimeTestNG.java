package testNG_Basics;

import navigationDashboard.NavigateToList;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import selenium_basics.CommonSeleniumCommands;

import java.time.Duration;

public class FristTimeTestNG {

    WebDriver driver;

    String browser = "chrome";
    public void launchBrowser() {
        String url = "https://cams-exim.com/admin";

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else {
            throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        driver.get(url);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        // Optionally use your navigation/dashboard object here
        NavigateToList nav = new NavigateToList();
    }

    @Test
    public void verifyLoggedUsername()
    {
        FristTimeTestNG obj = new FristTimeTestNG();
        obj.launchBrowser();
    }
}
