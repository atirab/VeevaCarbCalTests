package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass {

    protected WebDriver driver;


     //Navigate to the URL via chrome browser
     @BeforeMethod
     public void setUp(){
         driver = new ChromeDriver();
         driver.get("https://www.calculator.net/carbohydrate-calculator.html");
         driver.manage().window().maximize();
     }

     //After tests are done, close all the windows.
     @AfterMethod
    public void tearDown(){
         driver.quit();
     }
}