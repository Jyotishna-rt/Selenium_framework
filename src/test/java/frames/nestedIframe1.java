package frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class nestedIframe1 {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://v1.training-support.net/selenium/nested-iframes");


        WebElement nestedframe = driver.findElement(By.xpath("//iframe[@src=\"/selenium/nested-iframe1\"]"));
        driver.switchTo().frame(nestedframe);
        //first frame locate
//
        WebElement outerframe = driver.findElement(By.xpath("//iframe[@src=\"/selenium/frame1\"]"));
        driver.switchTo().frame(outerframe);

        driver.findElement(By.linkText("Click Me!")).click();

//        //inner frame
//
//        WebElement innerframe = driver.findElement(By.xpath("//iframe[@src=\"/selenium/frame2\"]"));
//        driver.switchTo().frame(innerframe);
//
//        //click
//        driver.findElement(By.id("actionButton")).click();
//
//        //back home page
//        driver.switchTo().defaultContent();
//
//        driver.findElement(By.xpath("//button[@onclick=\"goBack()\"]")).click();
//        Thread.sleep(2000);
//
//        driver.close();

    }
}
