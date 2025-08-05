package TestClass;



import TestBase.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;
import PageObject.AccountRegistrationPage;
import PageObject.HomePage;

public class TC001_AccountRegistrationTest extends BaseClass {


    @Test (groups = {"regression","master"})
    public void verifyAcoountRegistraion() {
        try {
            String pass = randomAlphaNumeric();
            HomePage hp = new HomePage(driver);
            hp.clickmyaccount();
            logger.info("clicked my account successfull");
            hp.clickregister();
            logger.info("Register page opened");
            AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
            regpage.setFirstName(randomString().toUpperCase());
            regpage.setLastName("Mishra");
            regpage.setEmail(randomString() + "@gmail.com");
            regpage.setPhone(randomNumber());
            regpage.setPassword(pass);
            regpage.setConfirmpass(pass);
            logger.info("All details provided");
            regpage.acceptPrivacy();
            regpage.setContinue();
            String Confmsg = regpage.setCnfirmMsg();
            if (Confmsg.equals("Your Account Has Been Created!")) {
                Assert.assertTrue(true);
            } else {
                logger.error("validation failed");
                logger.debug("Debug logs");
                Assert.assertTrue(false);
            }
            Assert.assertEquals(Confmsg, "Your Account Has Been Created!");

        } catch (Exception e) {
            Assert.fail();
        }
        logger.info("****Finished TC001****");


    }
}

