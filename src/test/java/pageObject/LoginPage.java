package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

    public LoginPage(WebDriver driver){
        super(driver);
    }

//locators

//input[@id='input-email']
//input[@id='input-password']
//input[@value='Login']


    @FindBy(xpath = "//input[@id='input-email']")
    WebElement userEmail;
    @FindBy(xpath = "//input[@id='input-password']") WebElement password;
    @FindBy(xpath = "//input[@value='Login']") WebElement btnlogin;

//mouse Action

    public void Username(String email){
        userEmail.sendKeys(email);
    }
    public void userPassword(String pwd){
        password.sendKeys(pwd);
    }
    public void ClickLogin(){
        btnlogin.click();
    }


}
