package frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class inlineFrame2 {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://v1.training-support.net/selenium/iframes");

      WebElement iframe2 =  driver.findElement(By.xpath("//iframe[@src=\"/selenium/frame2\"]"));

      driver.switchTo().frame(iframe2);

      //click on 2 frame

        driver.findElement(By.id("actionButton")).click();

        Thread.sleep(2000);

        driver.switchTo().defaultContent();
        driver.findElement(By.xpath("//button[@onclick=\"goBack()\"]")).click();

        Thread.sleep(2000);
        driver.close();


    }
}