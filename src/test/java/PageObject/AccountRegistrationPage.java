package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage
{
    public AccountRegistrationPage(WebDriver driver)
    {
        super(driver);
    }
    @FindBy(xpath = "//input[@id=\"input-firstname\"]")
    WebElement FirstName;
    @FindBy(xpath = "//input[@id=\"input-lastname\"]")
    WebElement LastName;
    @FindBy(xpath = "//input[@id=\"input-email\"]")
    WebElement Email;
    @FindBy(xpath = "//input[@id=\"input-telephone\"]")
    WebElement Telephone;
    @FindBy(xpath = "//input[@id=\"input-password\"]")
    WebElement Password;
    @FindBy(xpath = "//input[@id=\"input-confirm\"]")
    WebElement ConfirmPass;
    @FindBy(xpath = "//input[@name=\"agree\"]")
    WebElement Privacy;
    @FindBy(xpath = "//input[@class=\"btn btn-primary\"]")
    WebElement Continue;
    @FindBy(xpath = "//div[@id='content']//h1")
    WebElement ConfirmationMsg;


    public void setFirstName(String fname)
    {
        FirstName.sendKeys(fname);
    }
    public void setLastName(String lname)
    {
        LastName.sendKeys(lname);
    }
    public void setEmail(String email)
    {
        Email.sendKeys(email);
    }
    public void setPhone(String phone)
    {
        Telephone.sendKeys(phone);
    }
    public void setPassword(String password)
    {
        Password.sendKeys(password);
    }
    public void setConfirmpass(String password)
    {
        ConfirmPass.sendKeys(password);
    }
    public void acceptPrivacy()
    {
        Privacy.click();
    }
    public void setContinue()
    {
        Continue.click();
    }
    public String setCnfirmMsg()
    {
        try
        {
            return (ConfirmationMsg.getText());
        } catch (Exception e)
        {
            return (e.getMessage());
        }
    }


}
