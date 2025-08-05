package PageObject;

import org.apache.xmlbeans.impl.xb.xsdschema.SelectorDocument;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage
{
    public HomePage(WebDriver driver)
    {
        super(driver);
    }

    @FindBy(xpath = "//span[@class='caret']")
    WebElement MyAccount;

    @FindBy(xpath = "//a[@href='https://tutorialsninja.com/demo/index.php?route=account/register']")
    WebElement Register;

    @FindBy(xpath = "//a[@href='https://tutorialsninja.com/demo/index.php?route=account/login']")
    WebElement Login;

    public void clickmyaccount()
    {
        MyAccount.click();
    }
    public void clickregister()
    {
        Register.click();
    }
    public void clickLogin() { Login.click();}

}

