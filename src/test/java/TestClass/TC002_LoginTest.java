package TestClass;

import PageObject.HomePage;
import PageObject.LoginPage;
import PageObject.MyAccountPage;
import TestBase.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC002_LoginTest extends BaseClass {
    @Test(groups = {"sanity","master"})
    public void verifyTestLogin() {
        HomePage hp=new HomePage(driver);
        hp.clickmyaccount();
        hp.clickLogin();
        LoginPage lp = new LoginPage(driver);
        lp.enterMail(p.getProperty("mail"));
        lp.enterPass(p.getProperty("Password"));
        lp.hitLogin();
        MyAccountPage map=new MyAccountPage(driver);
        String accountmsg = map.accountConf();
        Assert.assertEquals(accountmsg, "My Account");

    }
}
