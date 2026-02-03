package Loctaors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class css {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        //get url
        driver.get("https://the-internet.herokuapp.com/login");
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.name("password")).sendKeys("SuperSecretPassword!");

           driver.findElement(By.cssSelector(".fa fa-2x fa-sign-in")).click();
    }
}
