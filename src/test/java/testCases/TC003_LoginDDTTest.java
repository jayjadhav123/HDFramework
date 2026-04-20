package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDTTest extends BaseClass {
    @Test(dataProvider = "LoginData", dataProviderClass= DataProviders.class,groups={"Data Driven"})
    public void verify_LoginDDT(String email,String pwd,String exp) {
        logger.info("****TC003_LoginDDTTest started****");
        try{

        HomePage hp1 = new HomePage(driver);
        hp1.clickMyaccount();
        hp1.clickLogin();
        logger.info("Clicked on login button");

        //login Page

        LoginPage lp = new LoginPage(driver);
        lp.setEmail(email);
        lp.setPassword(pwd);
        lp.clickLogin();

        //MyAccount Page
        MyAccountPage map = new MyAccountPage(driver);
        boolean targetPage = map.isMyAccountPageExists();

        if(exp.equalsIgnoreCase("Valid")){
            if(targetPage==true){
                map.clickLogout();
                Assert.assertTrue(true);
            }
            else{
                Assert.assertTrue(false);

            }
        }
        if(exp.equalsIgnoreCase("Invalid")){
            if(targetPage==true){
                map.clickLogout();
                Assert.assertTrue(false);
            }else{
                Assert.assertTrue(true);
            }
        }

    }catch(Exception e){
            Assert.fail();
        }
        logger.info("*****Finshed TC003_LoginDDTTest*****");

        }
}
