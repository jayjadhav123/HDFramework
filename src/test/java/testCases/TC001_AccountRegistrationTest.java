package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

import java.util.logging.Logger;

public class TC001_AccountRegistrationTest extends BaseClass {

    @Test(groups={"Regression","Master"})
    public void verify_account_registration() {
        try{

        logger.info("****Starting the TCO001_AccountRegistrationTest****");
        HomePage hp = new HomePage(driver);
        hp.clickMyaccount();
        logger.info("Clicked on My Account Link...");
        hp.clickMyRegister();
        logger.info("Clicked on Register Link...");

        AccountRegistrationPage rp = new AccountRegistrationPage(driver);

        logger.info("Providing customer details...");


        rp.setFirstName(randomString().toUpperCase());
        rp.setLastName(randomString().toUpperCase());
        rp.setEmail(randomAlphaNumeric()+"@gmail.com");

        rp.setTelePhone(randomNumber());

        String pass=randomAlphaNumeric(); //password need to be same in setPassword and setConfirmPassword that's why stored in single String variable

        rp.setPassword(pass);
        rp.setConfirmPassword(pass);

        rp.setCheckbox();
        rp.clickContinue();
        logger.info("Validating expected message...");

        String confmsg = rp.getConfirmationMsg();
        if(confmsg.equals("Your Account Has Been Created!"))
        {
            logger.info("Message is validated and correct");
            Assert.assertTrue(true);
        }
        else{
            logger.error("Test Failed");
            logger.debug("Debug logs...");
            Assert.assertTrue(false);
        }
        //Assert.assertEquals(confmsg, "Your Account Has Been Created!");
        }
        catch(Exception e)
        {

            Assert.fail();

        }
        logger.info("**** Finished TC001_AccountRegistrationTest ****");
    }
}

