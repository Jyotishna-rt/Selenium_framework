import org.openqa.selenium.JavascriptExecutor;

public class javascriptexecutor {


    private Object driver;
    JavascriptExecutor js = (JavascriptExecutor) driver;



    //get element attribute
   String value = (String) js.executeScript("return document.getElementById('element').value;");


    //click
  //  js.executeScript("argument[0].click();", element);

    //scroll

    // js.executeScript("argument[0].scrollIntoView(true);", element);


    //top to bottom

    // js.executeScript("window.scrollTo(0,0;");
    // js.executeScript(");
    }

