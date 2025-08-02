package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	public WebDriver driver;
	
	//constructor
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//locator
	@FindBy(xpath = "//input[@id='formEmail']")
	WebElement txtUserid;
	
    @FindBy(xpath = "//input[@id='formPassword']")
    WebElement txtPassword;
    
    @FindBy(xpath = "//button[@type='submit']")
    WebElement btnLogin;
    
    @FindBy(xpath = "//img[@alt='Password Not Visible']")
    WebElement eyeIcon;
    
    @FindBy(xpath = "//p[@class='normal-text']")
    WebElement errorMessage;
    
    //Actions
    public void enterUserid(String userId) {
    	txtUserid.sendKeys(userId);
    }
    
    public void enterPassword(String pwd) {
    	txtPassword.sendKeys(pwd);
    }
    
    public void toggledPasswordVisibility() {
    	eyeIcon.click();
    }
    
    public void clickLogin() {
    	btnLogin.click();
    }
    
    public boolean isLoginButtonEnabled() {
    	return btnLogin.isEnabled();
    }
    
    public String getErrorMessage() {
    	return errorMessage.getText();
    }

    public boolean areLoginPageElementPresent() {
    	boolean userIdPresent = txtUserid.isDisplayed();
    	boolean passwordPresent = txtPassword.isDisplayed();
    	boolean loginBtnPresent = btnLogin.isDisplayed();
    	boolean eyeIconPresent = eyeIcon.isDisplayed();
    	
    	return userIdPresent && passwordPresent && loginBtnPresent && eyeIconPresent;
    	
    }
	
    
    
	
}
