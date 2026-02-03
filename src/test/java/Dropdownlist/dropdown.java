package Dropdownlist;

import org.apache.poi.ss.formula.functions.T;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.concurrent.ThreadLocalRandom;

public class dropdown {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
     //locate the dropdown element
        WebElement Dropdown = driver.findElement(By.xpath("//*[@id=\"dropdown-class-example\"]"));
        //instance create dropdown

        //select  or deselect dropdown
        Select select = new Select(Dropdown);


       //1,  select by index
        select.selectByIndex(1);

        select.deselectByIndex(1);
        Thread.sleep(2000);


      // 2. by value
//        select.selectByValue("option2");
//        Thread.sleep(2000);
//
//        select.deselectByValue("option2");
//        Thread.sleep(2000);
//
//
//
//     //   select by visible text
//
//        select.selectByVisibleText("Option3");
//       Thread.sleep(2000);
//
//       select.deselectByVisibleText("Options3");
//       Thread.sleep(2000);
        driver.close();
    }
}


