package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;


public class FirstDemo {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://trytestingthis.netlify.app/");

        driver.findElement(By.id("uname")).sendKeys("test");
        Thread.sleep(2000);

        driver.findElement(By.id("pwd")).sendKeys("test");
        Thread.sleep(2000);

        driver.findElement(By.xpath("//input[@value='Login']")).click();
        Thread.sleep(2000);

        driver.quit();


    }
}