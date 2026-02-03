package javascriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class uploadFile {

    public static  void main(String[]args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.guru99.com/test/upload/");

        driver.manage().window().maximize();

        Thread.sleep(2000);
        WebElement upload = driver.findElement(By.name("uploadfile_0"));

        Thread.sleep(2000);
        upload.sendKeys("C:\\Users\\Jyotishna\\Documents\\question-compressed.pdf");
       driver.findElement(By.id("terms")).click();
       driver.findElement((By.id("submitbutton"))).click();

        //  driver.close();
    }
}
