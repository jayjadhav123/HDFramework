package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage{

    public MyAccountPage(WebDriver driver){
        super(driver);

    }

    @FindBy(xpath = "//h2[text()='My Account']")
    WebElement myAccHeader;

    // //div[@class='list-group']//a[text()='Logout']
    @FindBy(xpath="//a[text()='Logout' and @class='list-group-item']")
    WebElement logout;

    public boolean isMyAccountPageExists(){
        try{
            return(myAccHeader.isDisplayed());
        }catch (Exception e){
            return false;
        }
    }

    public void clickLogout(){
        logout.click();
    }
}
