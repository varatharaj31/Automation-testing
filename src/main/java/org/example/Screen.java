package org.example;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;

public class Screen {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
//        File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//        FileUtils.copyFile(src, new File("C:\\Users\\varatharajan\\OneDrive\\Pictures\\Screenshots\\screenshot1.png"));

        WebElement d= driver.findElement(By.id("dropdown-class-example"));
        File src = d.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(src, new File("C:\\Users\\varatharajan\\OneDrive\\Pictures\\Screenshots\\screenshot2.png"));

    }
}
