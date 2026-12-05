package testing;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class AnnotationsExample {
    @Test
    public void TestMethods(){
        System.out.println("TestMethod");
    }
    @BeforeMethod
    public void BeforeMethods(){
        System.out.println("BeforeMethod");
    }
    @AfterMethod
    public void AfterMethods(){
        System.out.println("AfterMethods");
    }
    @BeforeClass
    public void BeforeClass(){
        System.out.println("BeforeClass");
    }
    @AfterClass
    public void AfterClass(){
        System.out.println("AfterClass");
    }
    @BeforeTest
    public void BeforeTest(){
        System.out.println("BeforeTest");
    }
    @AfterClass
    public void AfterTest(){
        System.out.println("AfterClass");
    }
    @BeforeSuite
    public void BeforeSuite(){
        System.out.println("BeforeSuite");
    }
}
