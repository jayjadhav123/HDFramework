package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_AccountLoginTest extends BaseClass {
    @Test(groups={"Sanity","Master"})
    public void verify_account_login(){
        logger.info("****Starting the TC002_AccountLoginTest****");
            try {
                //Home Page
                HomePage hp1 = new HomePage(driver);
                hp1.clickMyaccount();
                hp1.clickLogin();
                logger.info("Clicked on login button");

                //login Page

                LoginPage lp = new LoginPage(driver);
                lp.setEmail(p.getProperty("email"));
                lp.setPassword(p.getProperty("password"));
                lp.clickLogin();

                //MyAccount Page
                MyAccountPage map = new MyAccountPage(driver);
                boolean targetPage = map.isMyAccountPageExists();

                Assert.assertEquals(targetPage, true, "Login Failed");// here if assertion failed then "Login Failed" message will print
                map.clickLogout();
            }catch (Exception e){
                Assert.fail();
            }


            logger.info("****Finished TC002_AccountLoginTest****");

    }

}
