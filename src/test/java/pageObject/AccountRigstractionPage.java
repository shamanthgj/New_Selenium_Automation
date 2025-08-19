package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRigstractionPage extends BasePage {

    public AccountRigstractionPage(WebDriver driver) {
        super(driver);
    }
    //Locators

    @FindBy(xpath = "//input[@id='input-firstname']")
    WebElement txtFirstname;
    @FindBy(xpath = "//input[@id='input-lastname']")
    WebElement txtLastname;
    @FindBy(xpath = "//input[@id='input-email']")
    WebElement email;
    @FindBy(xpath = "//input[@id='input-telephone']")
    WebElement TelNumber;
    @FindBy(xpath = "//input[@id='input-password']")
    WebElement newPassword;
    @FindBy(xpath = "//input[@id='input-confirm']")
    WebElement cnfPassword;
    @FindBy(xpath = "//input[@name='agree']")
    WebElement agreeMessage;
    @FindBy(xpath = "//input[@value='Continue']")
    WebElement btnContinue;
    @FindBy(xpath = "//div[@id='content']//h1") WebElement successMesage;

    //mouse Actions
    public void setFirstName(String fname) {
        txtFirstname.sendKeys(fname);
    }
    public void setLastName(String lname) {
        txtLastname.sendKeys(lname);
    }
    public void setgmail(String gmail) {
        email.sendKeys(gmail);
    }
    public void setTelNum(String telnum) {
        TelNumber.sendKeys(telnum);
    }
    public void setPassword(String pwd) {
        newPassword.sendKeys(pwd);
    }
    public void setCirPassword(String pwd) {
        cnfPassword.sendKeys(pwd);
    }
    public void setPrivacyPolice() {
        agreeMessage.click();
    }
    public void ClickContinue() {
        btnContinue.click();
    }

    public String getConfirmationMgs(){
        try{
return (successMesage.getText());
        } catch (Exception e) {
            return (e.getMessage());
        }
    }
}
