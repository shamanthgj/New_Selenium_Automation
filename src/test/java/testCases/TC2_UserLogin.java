package testCases;

import BasePack.BaseClass;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;

public class TC2_UserLogin extends BaseClass {

@Test(groups = {"Sanity","Master"})
public void userLogin() throws InterruptedException {
    try {
        //home page
        HomePage hp = new HomePage(driver);
        hp.clickMyaccount();
        hp.ClickLogin();
//login page
        LoginPage lp = new LoginPage(driver);
        Thread.sleep(3000);
        lp.Username(p.getProperty("username"));
        lp.userPassword(p.getProperty("Password"));
        Thread.sleep(3000);

        lp.ClickLogin();

//my account page
        MyAccountPage mya = new MyAccountPage(driver);
        boolean target = mya.isMyaccountDisplayed();
        Assert.assertTrue(target);
        Thread.sleep(3000);
        mya.ClickLogout();
    } catch (Exception e) {
        Assert.fail();
    }



}

}
