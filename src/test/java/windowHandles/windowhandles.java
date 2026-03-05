package windowHandles;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import java.time.Duration;
import java.util.Set;

public class windowhandles {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");


        driver.findElement(By.id("opentab")).click();
        //step 1 find window handles of parent tab

        String parentwindow = driver.getWindowHandle();
        Set<String> childwindow = driver.getWindowHandles();

        String expected_title = "QAClick Academy - A Testing Academy to Learn, Earn and Shine";

        //for loop

        for (String single_id : childwindow) {
            System.out.println(single_id);
            driver.switchTo().window(single_id);
            if (driver.getTitle().equals(expected_title)) {
                System.out.println("currenttab");
                break;
            }//end of my loop
        }
        driver.findElement(By.linkText("Access all our Courses")).click();
        driver.quit();
    }
}
