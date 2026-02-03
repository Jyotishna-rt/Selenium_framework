package Actions;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class alert {
    public static void main(String [] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.hyrtutorials.com/p/alertsdemo.html#google_vignette");

        driver.findElement(By.id("alertBox")).click();
        Thread.sleep(2000);
        Alert alert = driver.switchTo().alert();

        alert.accept();

        Thread.sleep(2000);
        driver.findElement(By.id("confirmBox")).click();
        Alert alert1 = driver.switchTo().alert();
        alert1.dismiss();

        Thread.sleep(2000);

        driver.findElement(By.id("promptBox")).click();
        Alert alert2 = driver.switchTo().alert();
        alert2.sendKeys("Hy jyotishna");
        alert2.accept();
    }
}
