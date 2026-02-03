package Utilities;

import java.io.FileReader;


public class configproperties {

    public static void main(String[] args) {
        System.out.println("Hello, IntelliJ!");

        //Step 1:Set the property of chrome driver location

        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Jyotishna\\Documents\\ACCOUNTING\\Java\\chromedriver-win64\\chromedriver.exe");
   //step 2: this statement will open a new chrome browser by casting web driver interface



    }
}