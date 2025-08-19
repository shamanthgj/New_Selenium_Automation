package testCases;

import BasePack.BaseClass;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;
import utilities.Dataproviders;

public class LoginDataDriven extends BaseClass {

    @Test(dataProvider = "LoginData", dataProviderClass = Dataproviders.class)
    public void dataDrivinUserLogin(String email,String pwd,String exp) throws InterruptedException {
try {
    //home page
    HomePage hp = new HomePage(driver);
    hp.clickMyaccount();
    hp.ClickLogin();
//login page
    LoginPage lp = new LoginPage(driver);
    Thread.sleep(3000);
    lp.Username(email);
    lp.userPassword(pwd);
    Thread.sleep(3000);

    lp.ClickLogin();

//my account page
    MyAccountPage mya = new MyAccountPage(driver);
    boolean target = mya.isMyaccountDisplayed();
    if (exp.equalsIgnoreCase("Valid")) {
        if (target == true) {
            mya.ClickLogout();
            Assert.assertTrue(true);
        } else {
            Assert.assertTrue(false);
        }
    }
    if (exp.equalsIgnoreCase("invalid")) {
        if (target == true) {
            mya.ClickLogout();
            Assert.assertTrue(false);
        } else {
            Assert.assertTrue(true);
        }
    }
} catch (Exception e) {
    Assert.fail();
}

    }

}
