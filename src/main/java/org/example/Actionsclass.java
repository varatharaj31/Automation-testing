package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actionsclass {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        Actions ac= new Actions(driver);
        ac.moveToElement( driver.findElement(By.name("enter-name"))).click().keyDown(Keys.SHIFT).sendKeys("testing").build().perform();

    }
}
