package javascriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class BROKENLINK
{

    public static void main(String[]args){

        WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.india.gov.in/");


            //list of all links

        List<WebElement> links = driver.findElements(By.tagName("a"));


        //for lopp
       for(WebElement alllink : links){

           String url = alllink.getDomAttribute("href");

           if(url!=null){

               try{
                   driver = new ChromeDriver();
                   driver.navigate().to(url);
                   {
                       System.out.println("Valid alllinks:"+url);
                   }
               }
               catch(Exception a){
                   System.out.println("Broken alllinksa:"+url);
               }
           }
        }

       driver.quit();
    }
}
