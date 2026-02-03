package javascriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class downloadFile {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.automationtesting.in/FileDownload.html#google_vignette");

        driver.manage().window().maximize();


        WebElement download = driver.findElement(By.linkText("Download"));
        download.click();


        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();",download);

        driver.findElement(By.id("textbox")).sendKeys("hy jyotsna here");
        driver.findElement(By.id("createTxt")).click();
        driver.findElement(By.id("link-to-download")).click();
        driver.close();

    }
}