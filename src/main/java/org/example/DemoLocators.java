package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoLocators {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
//        driver.findElement(By.id("openwindow")).click();
//        driver.findElement(By.className("btn-style")).click();
//        driver.findElement(By.name("enter-name")).sendKeys("testing");
//        driver.findElement(By.id("alertbtn")).click();
       // driver.findElement(By.cssSelector("input#alertbtn")).click();
    //    driver.findElement(By.cssSelector("input.btn-style")).click();

      //  driver.findElement(By.cssSelector("input[value='Alert']")).click();
        //driver.findElement(By.xpath("//input[@value='Alert']")).click();
        driver.findElement(By.xpath("//input(@value= 'Alert')")).click();


    }
}
