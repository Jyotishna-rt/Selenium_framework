package javascriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class javaScriptExcecutor {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        JavascriptExecutor js = (JavascriptExecutor) driver;
        //1. click a button
        js.executeScript("document.getElementByID('checkBoxOption1').click();");


        //2. send text

        js.executeScript("document.getElementByID('autocomplete').value='jyotishna hy';");


        //3.scroll down

        js.executeScript("window.scrollBy(0,250)");

        WebElement auto = driver.findElement(By.id("autocomplete"));
        js.executeScript("arguments[0].scrollIntoView();",auto);


    }
}
