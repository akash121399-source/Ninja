package utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.util.HashMap;
import java.util.Map;

public class Driver {
	
	 public static WebDriver driver;

	    public static WebDriver getDriver() {
	        if (driver == null) {
	            WebDriverManager.chromedriver().setup();

	            ChromeOptions options = new ChromeOptions();

	            Map<String, Object> prefs = new HashMap<>();
	            prefs.put("credentials_enable_service", false);
	            prefs.put("profile.password_manager_enabled", false);
	            prefs.put("profile.password_manager_leak_detection", false);
	            options.setExperimentalOption("prefs", prefs);

	            options.addArguments("--disable-features=PasswordLeakDetection,LeakDetectionUnauthenticated,PasswordManagerOnboarding");
	            options.addArguments("--disable-save-password-bubble");
	            options.addArguments("--incognito"); // fresh session, no signed-in Google account features

	            driver = new ChromeDriver(options);
	            driver.manage().window().maximize();
	        }
	        return driver;
	    }

	    public static void quitDriver() {
	        if (driver != null) {
	            driver.quit();
	            driver = null;
	        }
	    }
	
}
