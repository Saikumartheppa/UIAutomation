import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTestCase {
    public static void main(String[] args){

        System.out.println("First test Case");
        // 1 . Launch Browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        // 2. open URL
        driver.get("https://www.google.com");
        // Validate title should be "Your Store"
        String actualTitle = driver.getTitle();
        System.out.println(actualTitle);
        if(actualTitle.equals("Google")){
            System.out.println("Test Passed");
        }else{
            System.out.println("Test Failed");
        }
    }
}
