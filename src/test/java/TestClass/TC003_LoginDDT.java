package TestClass;

/* Data is valid-->login successfull-->test passed--->logout
Data is valid--->login unsuccessful-->test failed

Data is invalid-->login successful--->test failed-->logout
Data is invalid-->login unsuccessful-->test passed
 */

import PageObject.HomePage;
import PageObject.LoginPage;
import PageObject.MyAccountPage;
import TestBase.BaseClass;
import Utilities.DataProviders;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class TC003_LoginDDT extends BaseClass {
    @Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class,groups = {"dataproviders","master"})
    public void verifyLoginData(String mail, String pass, String exp) {
        logger.info("****Start ot TC003****");
        try {
            HomePage hp = new HomePage(driver);
            hp.clickmyaccount();
            hp.clickLogin();
            LoginPage lp = new LoginPage(driver);
            lp.enterMail(mail);
            lp.enterPass(pass);
            lp.hitLogin();
            MyAccountPage accpage = new MyAccountPage(driver);
            boolean maccpage = accpage.isMyaccountpPageExist();
            //boolean iswarn=accpage.isWarningPresent();
            System.out.println(maccpage);
            if (exp.equalsIgnoreCase("valid")) {
                if (maccpage== true) {
                    accpage.setLogout();
                    Assert.assertTrue(true);

                } else {
                    Assert.assertTrue(false);
                }
            }
            else if (exp.equalsIgnoreCase("invalid"))
            {
                if (maccpage== true)
                {
                    accpage.setLogout();
                    Assert.assertTrue(false);
                }
                else
                {

                    Assert.assertTrue(true);
                }

            }

        } catch (Exception e) {
            Assert.fail();
        }
        logger.info("****TC_003 Finished****");
    }
}
