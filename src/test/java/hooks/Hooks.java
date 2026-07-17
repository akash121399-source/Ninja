package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utilities.Driver;

public class Hooks {
	
	@Before
	public void setUp() {
		Driver.getDriver().get("https://tutorialsninja.com/demo/");
		System.out.println("++ Browser launched and application opened");
		//System.out.println("++ Browser Launch");
		//System.out.println("++ Application URL got Open in the Browser");
	}
	
	
	@After
	public void closeDown() {
		System.out.println("++ Closing browser");
		Driver.quitDriver();
		//System.out.println("Logout from the Application--");
		//System.out.println("Browser got Close--");
	}

}
