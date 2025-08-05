package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage
{
    public LoginPage(WebDriver driver)
    {
        super(driver);
    }

    @FindBy(xpath = "//input[@name='email']")
    WebElement loginmail;
    @FindBy(xpath = "//input[@name='password']")
    WebElement loginpass;
    @FindBy(xpath = "//input[@type='submit']")
    WebElement clicklogin;





    public void enterMail(String mail)
    {
        loginmail.sendKeys(mail);
    }
    public void enterPass(String Password)
    {
       loginpass.sendKeys(Password);
    }
    public void hitLogin()
    {
        clicklogin.click();
    }




}
