// package com.example;

// import org.openqa.selenium.By;
// import org.openqa.selenium.WebDriver;
// import org.openqa.selenium.WebElement;
// import org.openqa.selenium.chrome.ChromeDriver;
// // import org.testng.Assert;
// // import org.testng.annotations.AfterMethod;
// // import org.testng.annotations.BeforeMethod;
// // import org.testng.annotations.Test;

// /**
//  * Hello world!
//  *
//  */
// public class App {
//     private WebDriver driver;

//     //@BeforeMethod
//     public void SetUp() {
//         System.setProperty("webdriver.chrome.driver", "C:\\webdriver\\chromedriver.exe");
//         driver = new ChromeDriver();
//         driver.manage().window().maximize();
//     }
    
//     @Test
//     public void Test() throws InterruptedException{
//         driver.get("https://es.duolingo.com/log-in?isLoggingIn=true");
//         Thread.sleep(1000000);
//     }

//     @AfterMethod
//     public void quitNav() {
//         driver.quit();
//     }
// }
