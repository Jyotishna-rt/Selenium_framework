import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class pollingfrequency {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        // Fluent Wait with polling frequency
        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(30))       // Total wait time
                .pollingEvery(Duration.ofSeconds(2))       // Check every 2 seconds
                .ignoring(NoSuchElementException.class);   // Ignore exception

        // Example element
        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("checkBoxOption1"))
        );

        element.click();

        System.out.println("Element clicked successfully");

        driver.quit();
    }
}
