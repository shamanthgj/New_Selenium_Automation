package testCases;

import BasePack.BaseClass;
import org.apache.commons.lang3.RandomStringUtils;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObject.AccountRigstractionPage;
import pageObject.HomePage;

public class TC_AccountRigstraction extends BaseClass {


@Test(groups = {"Regression"," Master"})
public void userRegister() throws InterruptedException {
    try {
        logger.info("***** Starting the TESTcase *******");
        HomePage hp = new HomePage(driver);
        logger.info("Clicking on MyAccount");
        hp.clickMyaccount();
        Thread.sleep(3000);
        logger.info("Clicking on Register Account");
        hp.clickRegister();
        Thread.sleep(3000);

        logger.info("Providing the User details");
        AccountRigstractionPage ar = new AccountRigstractionPage(driver);
        ar.setFirstName(randomAlphabat());
        ar.setLastName(randomAlphabat());
        ar.setgmail(randomAlphabat() + "@gmail.com");
        Thread.sleep(3000);
        ar.setTelNum(randomNumaric());
        String pwds = randomAlphabatNumaric();
        ar.setPassword(pwds);
        ar.setCirPassword(pwds);
        ar.setPrivacyPolice();
        logger.info("Clicking on ContinueButton");
        ar.ClickContinue();
        Thread.sleep(3000);
        logger.info("Checking the confirmation message");
        String susmessage = ar.getConfirmationMgs();
//        Assert.assertEquals(susmessage, "Your Account Has Been Created!");
if(susmessage.equals("Your Account Has Been Created!")){
   Assert.assertTrue(true);
}
else{
    logger.error("Test Failed");
    logger.debug("Debug Logs");
    Assert.assertTrue(false);
}
    } catch (Exception e) {
        Assert.fail();
    }
    logger.info("***** Completed the TESTcase *******");
}

}
