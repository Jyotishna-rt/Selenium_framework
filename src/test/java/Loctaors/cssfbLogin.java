package Loctaors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssfbLogin {
    public static void main(String[]args){
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.facebook.com/login");
        driver.findElement(By.cssSelector("#email")).sendKeys("jyotishna.rawat@hostbooks.com");
        driver.findElement(By.cssSelector("#pass")).sendKeys("76768787");
        driver.findElement(By.cssSelector("#loginbutton")).click();

        driver.close();
    }
}
