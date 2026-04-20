package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{

    public AccountRegistrationPage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath="//input[@id='input-firstname']")
    WebElement txtFirstname;

    @FindBy(xpath="//input[@id='input-lastname']")
    WebElement txtLastname;

    @FindBy(xpath="//input[@id='input-email']")
    WebElement txtEmail;


    @FindBy(xpath="//input[@id='input-telephone']")
    WebElement txtTelephone;

    @FindBy(xpath="//input[@id='input-password']")
    WebElement txtPassword;

    @FindBy(xpath="//input[@id='input-confirm']")
    WebElement txtConfirmPassword;

    @FindBy(xpath="//input[@name='agree']")
    WebElement chkPolicy;

    @FindBy(xpath="//input[@class='btn btn-primary']")
    WebElement btnContinue;

    @FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
    WebElement msgConfirmation;


    public void setFirstName(String fname){
        txtFirstname.sendKeys(fname);
    }

    public void setLastName(String lname){
        txtLastname.sendKeys(lname);
    }

    public void setEmail(String email){
        txtEmail.sendKeys(email);
    }
    public void setTelePhone(String telephone){
        txtTelephone.sendKeys(telephone);
    }

    public void setPassword(String password){
        txtPassword.sendKeys(password);
    }

    public void setConfirmPassword(String ConfirmPassword){
        txtConfirmPassword.sendKeys(ConfirmPassword);
    }
    public void setCheckbox(){
        chkPolicy.click();
    }
    public void clickContinue(){
        btnContinue.click();
    }

    public String getConfirmationMsg(){
        try {
            return (msgConfirmation.getText());

        }
        catch(Exception e){
            return(e.getMessage());

        }
    }

}
