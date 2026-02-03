package Loctaors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class multipleradiobutton {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        List<WebElement> radiosbuttons = driver.findElements(By.xpath("//input[@name='radioButton']"));
        for(WebElement button :radiosbuttons) {
            button.click();
        }
//        for(int i=0; i<radios.size(); i++){
//            radios.get(i).click();
            Thread.sleep(2000);
            driver.close();
        }

    }

