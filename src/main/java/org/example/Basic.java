package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.Iterator;
import java.util.Set;

public class Basic {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.salesforce.com/au/");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//*[@id=\"1746598729316_13jt\"]/div[1]/article/div[2]/div/pbc-button[1]/a")).click();
        Thread.sleep(3000);
        Set<String> windowhandles = driver.getWindowHandles();
        System.out.println(windowhandles);
        Iterator<String> iterator = windowhandles.iterator();
        String parentwindow = iterator.next();
        String childwindow = iterator.next();
        driver.manage().window().maximize();
        driver.switchTo().window(childwindow);
        driver.findElement(By.name("UserFirstName")).sendKeys("standard-user");
        driver.findElement(By.name("UserLastName")).sendKeys("standard-name");
    }
}

