package Loctaors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class diifflocators {
    public static void main(String[] args){
        //step1: set property of chromdriver-path

        System.setProperty("Webdriver.chromedriver","C:\\Users\\Jyotishna\\Documents\\ACCOUNTING\\Java\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        //step 2: it will a new chrome browser

        WebDriver driver = new ChromeDriver();
        // driver.get("https://www.google.com");
        driver.get("https://the-internet.herokuapp.com/login");
        driver.findElement(By.name("email")).sendKeys("jyotsna");
        driver.findElement(By.id("password")).sendKeys("jsna102");
        driver.findElement(By.tagName("i")).click();
        driver.findElement(By.cssSelector("i.fa-sign-in")).click();
        driver.findElement(By.partialLinkText("Elemental"));
        driver.findElement(By.linkText("Elemental Selenium")).click();

    }
}
