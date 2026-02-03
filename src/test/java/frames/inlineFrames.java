package frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class inlineFrames {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://v1.training-support.net/selenium/iframes");


        //switch tab 1
        driver.switchTo().frame(0);
        WebElement iframe = driver.findElement(By.id("actionButton"));

        iframe.click();

        //back to window
        driver.switchTo().defaultContent();

        driver.findElement(By.xpath("//button[@onclick=\"goBack()\"]")).click();


        Thread.sleep(2000);

    }
}