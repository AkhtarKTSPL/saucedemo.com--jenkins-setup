package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import driver.DriverFactory;

public class BasePage {
	

	 protected WebDriver driver;
	    protected WebDriverWait wait;

	    public BasePage() {

	        driver = DriverFactory.getDriver();

	        wait = new WebDriverWait(
	                driver,
	                Duration.ofSeconds(10)
	        );
	    }

	    protected void click(WebElement element) {

	        wait.until(
	                ExpectedConditions.elementToBeClickable(element)
	        ).click();
	    }

	    protected void enterText(WebElement element, String text) {

	        wait.until(
	                ExpectedConditions.visibilityOf(element)
	        );

	        element.clear();
	        element.sendKeys(text);
	    }

	    protected String getText(WebElement element) {

	        return wait.until(
	                ExpectedConditions.visibilityOf(element)
	        ).getText();
	    }
	   

}
