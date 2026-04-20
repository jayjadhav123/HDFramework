package testBase;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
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
    public static WebDriver driver;// to make the common variable for multiple objects( Base class is having their own driver and in ExtentReportManager class object of Base class is created
    public Logger logger;
    public Properties p;

    @BeforeClass(groups={"Sanity","Regression","Master"})
    @Parameters({"os","Browser"})
    public void setUp(String os,String br) throws IOException {

        FileReader file =new FileReader("./src//main//resources//config.properties");
        p=new Properties();
        p.load(file);

        logger= LogManager.getLogger(this.getClass());//Predefined class to dynamically take the class for logging

        switch(br.toLowerCase())
        {
           case "chrome": driver = new ChromeDriver();
           break;
           case "edge": driver= new EdgeDriver();
           break;
           case "firefox": driver= new FirefoxDriver();
           break;
           default: System.out.println("Invalid browser name..");
           return;

        }
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get(p.getProperty("url"));


    }

    @AfterClass(groups={"Sanity","Regression","Master"})
    public void tearDown() {
        driver.quit();
    }
    // below are the methods to create random Strings, numbers, alphanumeric values which are used as a test data, so every time it generates new random test data to register
    public String randomString() {
        String generatedstring = RandomStringUtils.randomAlphabetic(5); //for this 2 dependencies are added commons lang and commons io as they dont belong to Java
        return generatedstring;

    }

    public String randomNumber() {
        String generatednumber = RandomStringUtils.randomNumeric(5); //for this 2 dependencies are added commons lang and commons io as they dont belong to Java
        return generatednumber;

    }

    public String randomAlphaNumeric() {
        String generatedstring = RandomStringUtils.randomAlphabetic(4);
        String generatednumber = RandomStringUtils.randomNumeric(4); //for this 2 dependencies are added commons lang and commons io as they dont belong to Java
        return (generatedstring+generatednumber);

    }
    public String captureScreen(String tname) throws IOException {

        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;  //2nd driver of object Base class created in ExtentReportManager utilities class
        File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

        String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp + ".png";
        File targetFile=new File(targetFilePath);

        sourceFile.renameTo(targetFile);

        return targetFilePath;

    }
}
