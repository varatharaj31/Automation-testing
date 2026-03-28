package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.sql.Driver;

public class Testingdemo {
    public static void main(String[] args) {
        WebDriver fd = new ChromeDriver();
        fd.get("https://mvnrepository.com/");
        fd.manage().window().maximize();
        System.out.println("Title is "+fd.getTitle());
        System.out.println("Current URL is "+fd.getCurrentUrl());
        System.out.println("Page Source is "+fd.getPageSource());
        fd.close();
    }
}
