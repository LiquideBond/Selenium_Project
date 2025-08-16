package selenium_basics;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

public class WaitUtils {

	public static void setImplicitWait(WebDriver driver) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
}
