package page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;

public class LoginPage extends BasePage{
	
	
	
	  @FindBy(id = "user-name")
	    private WebElement username;

	    @FindBy(id = "password")
	    private WebElement password;

	    @FindBy(id = "login-button")
	    private WebElement loginButton;

	    @FindBy(css = "[data-test='error']")
	    private WebElement errorMessage;

	    public LoginPage() {

	        PageFactory.initElements(driver, this);
	    }

	    public void enterUsername(String user) {

	        enterText(username, user);
	    }

	    public void enterPassword(String pass) {

	        enterText(password, pass);
	    }

	    public void clickLogin() {

	        click(loginButton);
	    }

	    public String getErrorMessage() {

	        return getText(errorMessage);
	    }

	    public void login(String user, String pass) {

	        enterUsername(user);
	        enterPassword(pass);
	        clickLogin();
	    }

}
