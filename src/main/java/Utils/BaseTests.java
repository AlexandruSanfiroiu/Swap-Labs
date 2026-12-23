package Utils;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;


public class BaseTests {
    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setup(){

      ChromeOptions chromeOptions=new ChromeOptions();
        chromeOptions.addArguments("--incognito");
        chromeOptions.addArguments("start-maximized");
        chromeOptions.addArguments("--lang=en-US");
        chromeOptions.addArguments("--disable-search-engine-choice-screen");
        driver=new ChromeDriver(chromeOptions);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));



    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(){
       if (driver != null){
           driver.quit();
       }
    }
}
