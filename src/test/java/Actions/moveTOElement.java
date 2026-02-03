package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class moveTOElement {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.ebay.com");


        //step 1 store actions
        WebElement art = driver.findElement(By.linkText("Collectibles and Art"));
        //step 2 create aan object for action class

        Actions act = new Actions(driver);
        act.moveToElement(art).build().perform();
    }

}
