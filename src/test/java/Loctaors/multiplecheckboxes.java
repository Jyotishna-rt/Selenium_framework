package Loctaors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class multiplecheckboxes {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

    List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@type='checkbox']"));
    for(WebElement check :checkboxes){
        check.click();
        Thread.sleep(2000);
    }
    driver.close();
    }
}
