import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class TestngDemo {
    @Test(groups = {"ateam"})
   // @Parameters({"URL"})
    public void Method(String name){
        System.out.println(" testng "+ name);
    }

    @Test(groups = {"ateam"})
    public void bMethod(){
        System.out.println("b testng ");
    }
    @Test(groups = {"ateam"})
    public void cMethod(){
        System.out.println("  c testng ");
    }

    @Test
    public void amethod(){
        WebDriver df = new ChromeDriver();
        df.get("https://rahulshettyacademy.com/AutomationPractice/");
        df.findElement(By.id("dropdown-class-example"));
        System.out.println(" testng 1");
    }

    @BeforeMethod
    public void beforetest(){
        System.out.println("beforemrthod");
    }

}
