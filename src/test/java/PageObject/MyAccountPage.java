package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage{


    public MyAccountPage(WebDriver driver) {
        super(driver);
    }
    @FindBy(xpath = "//a[@href='https://tutorialsninja.com/demo/index.php?route=account/logout']")
    WebElement logout;


    @FindBy(xpath = "//div[@id='content']/h2")
    WebElement myaccount;

    @FindBy(xpath = "//ul[@class='list-inline']/li[2]")
    WebElement myaccountlog;
    @FindBy(xpath = "//div[@class=\"alert alert-danger alert-dismissible\"]")
    WebElement warningmsg;

    public void setLogout(){
        myaccountlog.click();
        logout.click();

    }

    public String accountConf()
    {
        try {
            //My Account
            return (myaccount.getText());
        } catch (Exception e) {
            return (e.getMessage());
        }

    }

    public boolean isMyaccountpPageExist()
    {
        return (myaccount.isDisplayed());
    }
    public boolean isWarningPresent(){
        return (warningmsg.isDisplayed());
    }
}
