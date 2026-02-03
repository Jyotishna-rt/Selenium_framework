package Actions;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class doubleClick {

    public static void main(String [] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.guru99.com/test/simple_context_menu.html");


        WebElement DoubleClick = driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));

        Actions act = new Actions(driver);
        act.doubleClick(DoubleClick).build().perform();
     Thread.sleep(2000);
    //handle ALERT
        Alert alert = driver.switchTo().alert();
        alert.accept();
        driver.close();
    }
}
