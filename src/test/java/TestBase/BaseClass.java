package TestBase;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;//log4j
import org.apache.logging.log4j.core.Logger;//log4j
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

public class BaseClass {
    public static WebDriver driver;
    public Logger logger;
    public Properties p;
    @BeforeClass(groups = {"sanity","master","regression"})
    @Parameters({"os","browser"})
    public void setUp(String os, String br) throws IOException {

        FileReader file=new FileReader("./src//main//resources//config.properties");
        p=new Properties();
        p.load(file);
        logger= (Logger) LogManager.getLogger(this.getClass());
        switch (br.toLowerCase())
        {
            case "chrome":driver=new ChromeDriver();break;
            case "edge":driver=new EdgeDriver();break;
            case "firefox":driver=new FirefoxDriver();break;
            default:
                System.out.println("Invalid Browser");return;
        }

        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(p.getProperty("url"));
        driver.manage().window().maximize();
    }
    @AfterClass(groups = {"sanity","master","regression"})
    public void tearDown() {
        this.driver.quit();
    }


    public String randomString()
    {
        String string= RandomStringUtils.randomAlphabetic(5);
        return string;
    }
    public String randomNumber()
    {
        String num= RandomStringUtils.randomNumeric(10);
        return num;
    }
    public String randomAlphaNumeric()
    {
        String alpha= RandomStringUtils.randomAlphabetic(5);
        String numeric= RandomStringUtils.randomNumeric(10);
        return (alpha+"@"+numeric);
    }

    public String captureScreen(String tname) throws IOException
    {
        String timeStamp=new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        TakesScreenshot takesScreenshot=(TakesScreenshot) driver;
        File sourceFile=takesScreenshot.getScreenshotAs(OutputType.FILE);

        String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\"+ tname + "_"+timeStamp+ ".png";
        File targetFile=new File(targetFilePath);

        sourceFile.renameTo(targetFile);

        return targetFilePath;

            }
        }
