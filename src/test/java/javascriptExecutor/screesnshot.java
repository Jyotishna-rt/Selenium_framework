package javascriptExecutor;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;

public class screesnshot {

    public static void main(String[] args) throws IOException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        driver.manage().window().maximize();


        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement booktrain = driver.findElement(By.xpath("//iframe[@ name = 'iframe-name']"));

        js.executeScript("arguments[0].scrollIntoView();", booktrain);

        //screenshot instance create krna

        TakesScreenshot ts = (TakesScreenshot) driver;

        //call get as screenshot method as store inside a file

         File srcfilw =  ts.getScreenshotAs(OutputType.FILE);

         /// create permanent file

        File dest = new File("C:\\Users\\Jyotishna\\Documents\\ACCOUNTING\\Revision\\API\\Rest assured\\screenshot.png");

        //setp 4 copy file from src to dest

        FileUtils.copyFile(srcfilw,dest);

        driver.close();
    }

}
