package testing;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HerokuApp {
    @Test
    public void sai() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        driver.quit();
    }
    @Test
    public void ushu() throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.get("https://maya.adityauniversity.in/sign-in");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        driver.quit();
    }
}
