package Loctaors;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        //get url
        driver.get("https://the-internet.herokuapp.com/login");
        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.name("password")).sendKeys("SuperSecretPassword!");

        //tagname is not right locator here
       // driver.findElement(By.tagName(" Login")).click();
       // driver.findElement(By.className("radius")).click();
        driver.findElement(By.xpath("//*[@id=\"login\"]/button")).click();
        driver.findElement(By.linkText("Elemental Selenium")).click();
        driver.close();


    }

    public static class Textbox {
        public static void main(String[] args) throws InterruptedException {
            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://rahulshettyacademy.com/AutomationPractice/");
            driver.findElement(By.id("autocomplete")).sendKeys("jyotsna");
            Thread.sleep(2000);
            driver.close();
        }
    }

    public static class particularButton {

        public static void main(String[] args) throws InterruptedException {
            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://rahulshettyacademy.com/AutomationPractice/");

            WebElement button_click = driver.findElement(By.xpath("/html/body/header/div/button[2]"));

            button_click.click();
            Thread.sleep(5000);
            driver.close();
        }
    }
}
