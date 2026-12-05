package testing;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class softassertexample {
    @Test
    public void example() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://maya.adityauniversity.in/sign-in");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("/sign-in")).click();
        Thread.sleep(3000);
        driver.findElement(By.name("roll_no")).sendKeys("23MH1A05G4", Keys.ENTER);
        Thread.sleep(3000);
        SoftAssert softAssert  =new SoftAssert();
        String ActualTitle = driver.getTitle();
        String ExpectedTitle = "Sign in";
        softAssert.assertEquals(ExpectedTitle, ActualTitle, "Title is mismatch");
        Thread.sleep(3000);

        //password
        String actualpass = driver.findElement(By.name("password")).getAttribute("value");
        String expectedpass = "";
        softAssert.assertEquals(expectedpass, actualpass, "Password is Mismatch");
        Thread.sleep(3000);
        driver.quit();
        softAssert.assertAll();
    }
}
