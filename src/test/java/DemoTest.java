import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DemoTest {
    @Test
    public void amethod(){
        WebDriver df = new ChromeDriver();
        df.get("https://rahulshettyacademy.com/AutomationPractice/");
        df.findElement(By.id("dropdown-class-example"));
        System.out.println(" testng 1");
    }

    @Test
    public void beforetest(){
        System.out.println("beforemrthod");
    }
}
