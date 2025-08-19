package BasePack;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.poi.ss.formula.atp.Switch;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;//log4j
import org.apache.logging.log4j.Logger;//log4j
import org.testng.annotations.Parameters;

public class BaseClass {
public static WebDriver driver;
public Logger logger;
public Properties p;

   @BeforeClass(groups = {"Sanity","Regression","Master"})
   @Parameters({"os","browser"})
   public void setUp( String os,String br) throws IOException {

       FileInputStream file = new FileInputStream("./src//main//resources//config.properties");
       p = new Properties();
       p.load(file);
//it will run through selenium Grid
       if(p.getProperty("execution_env").equalsIgnoreCase("remote")){
           DesiredCapabilities caps = new DesiredCapabilities();
         //os
           if(os.equalsIgnoreCase("Window")){
               caps.setPlatform(Platform.WIN11);
           }else if(os.equalsIgnoreCase("Mac")){
               caps.setPlatform(Platform.MAC);
           }
           else if(os.equalsIgnoreCase("linux")) {
               caps.setPlatform(Platform.LINUX);
           }
           else{
               System.out.println("NO Matching OS");
           }

           //browser

           switch(br.toLowerCase())
           {
               case "chrome":caps.setBrowserName("chrome");break;
               case "edge":caps.setBrowserName("MicrosoftEdge");break;
               case "firefox":caps.setBrowserName("Firefox");break;
               default :System.out.println("No Matching Browser"); return;
           }
           driver = new RemoteWebDriver(new URL(" http://localhost:4444/wd/hub"),caps);
           }


//it will run locally
       if(p.getProperty("execution_env").equalsIgnoreCase("local")){
           switch(br.toLowerCase())
           {
               case "chrome":driver = new ChromeDriver();break;
               case "edge":driver = new EdgeDriver();break;
               case "firefox":driver = new FirefoxDriver();break;
               default :System.out.println("Invalid Browser"); return;
           }
       }

       logger = LogManager.getLogger(this.getClass());
//       driver = new ChromeDriver();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       driver.get(p.getProperty("url"));
       driver.manage().window().maximize();
   }

   @AfterClass(groups = {"Sanity","Regression","Master"})
    public void tearDown(){
       driver.quit();

   }
    public String randomAlphabat(){
        String randomAlp = RandomStringUtils.randomAlphabetic(5);
        return randomAlp;
    }
    public String randomNumaric(){
        String randomNum =RandomStringUtils.randomNumeric(10);
        return randomNum;
    }
    public String randomAlphabatNumaric(){
        String randomAlph =RandomStringUtils.randomAlphabetic(5);

        String randomNumb =RandomStringUtils.randomNumeric(10);
        return (randomAlph+"@"+randomNumb);

    }
    public String takeScreenshot(String screenshotName) throws IOException {
        String dateName = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        String destFolder = System.getProperty("user.dir") + "/reports/screenshots/";
        File finalDestination = new File(destFolder + screenshotName + dateName + ".png");

        FileUtils.copyFile(source, finalDestination);

        // Return relative path for ExtentReports
        return "screenshots/" + screenshotName + dateName + ".png";
    }


}


