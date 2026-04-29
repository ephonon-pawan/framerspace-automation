package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void validLoginTest() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click Login button
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\\\"root\\\"]/div[2]/header/div/div/div[4]/button[3]")
        )).click();

        // Enter credentials
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")))
                .sendKeys("pawan@ephonon.com");

        driver.findElement(By.id("password")).sendKeys("1234@Pawan");

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // ✅ Dashboard verification (Advance menu)
        WebElement advanceMenu = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[@id=\"root\"]/div[2]/header/div/div/div[4]/div/div[3]/div")
                )
        );

        Assert.assertTrue(advanceMenu.isDisplayed(), "Login failed → Dashboard not visible");
    }

    @Test(priority = 2)
    public void invalidLoginTest() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click Login button
    driver.manage().window().maximize();
        
        driver.findElement(By.xpath("//*[@id=\"root\"]/div[2]/header/div/div/div[4]/button[3]")).click();
        
        Thread.sleep(2000);

        // Enter wrong credentials
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")))
                .sendKeys("wrong@mail.com");

        driver.findElement(By.id("password")).sendKeys("wrong123");

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        // ❌ Error message validation (update based on real UI)
        WebElement errorMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//p[contains(text(),'Invalid')]")
                )
        );

        Assert.assertTrue(errorMsg.isDisplayed(), "Error message not displayed!");
    }
}