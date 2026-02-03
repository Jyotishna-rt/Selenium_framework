package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class draganddrop {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https:////demo.automationtesting.in/Static.html");

        WebElement s = driver.findElement(By.id("dragarea"));

        WebElement s2 = driver.findElement(By.id("droparea"));

        Actions act = new Actions(driver);
        act.dragAndDrop(s,s2).build().perform();
    }
}