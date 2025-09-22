package Page;
import Util.Util;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import static Util.Util.driver;

public class LoginPage {
    public LoginPage(){
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//input[@formcontrolname=\"username\"]")
    WebElement loginUserName;

    @FindBy(xpath = "//input[@type=\"password\"]")
    WebElement loginPasswordName;

    @FindBy(xpath = "//button[text()='Sign In']")
    WebElement loginSignInButton;

    @FindBy(xpath = "//div[@aria-label=\"Invalid Email Id / Mobile No or Password.\"]")
    WebElement loginErrorMessage;

    public void loginToTheApplication(String userName, String password){
        loginUserName.sendKeys(userName);
        loginPasswordName.sendKeys(password);
        loginSignInButton.click();
    }

    public String getErrorMessage(){
        Util.waitToPresenceTheElement(loginErrorMessage,5);

        return loginErrorMessage.getText();
    }
}
