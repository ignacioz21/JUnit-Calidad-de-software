    package com.example;


    import org.openqa.selenium.By;
    import org.openqa.selenium.WebDriver;
    import org.openqa.selenium.WebElement;
    import org.openqa.selenium.chrome.ChromeDriver;
    import org.openqa.selenium.chrome.ChromeOptions;
    import org.testng.annotations.AfterMethod;
    import org.testng.annotations.BeforeMethod;
    import org.testng.annotations.Test;

    public class AppTest {
        private WebDriver driver;

        @BeforeMethod
        public void SetUp() {
            System.setProperty("webdriver.chrome.driver", "C:\\webdriver\\chromedriver.exe");

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--remote-allow-origins=*");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--no-sandbox");
        
            driver = new ChromeDriver(options);
            driver.manage().window().maximize();
        }
        
        @Test
        public void Test() throws InterruptedException{
            int sleepVal = 1500;
            int sleepValLong = 8000;
            driver.get("https://es.duolingo.com/log-in?isLoggingIn=true");
            driver.findElement(By.cssSelector("button[data-test='sign-up-button']")).click();
            Thread.sleep(sleepVal);
            driver.findElement(By.cssSelector("input[data-test='age-input']")).sendKeys("60");
            Thread.sleep(sleepVal);
            driver.findElement(By.cssSelector("button[data-test='continue-button']")).click();
            Thread.sleep(sleepVal);
            driver.findElement(By.cssSelector("input[data-test='full-name-input']")).sendKeys("Mariano");
            Thread.sleep(sleepVal);
            driver.findElement(By.cssSelector("input[data-test='email-input']")).sendKeys("ignaciozp21@gmail.com");
            Thread.sleep(sleepVal);
            driver.findElement(By.cssSelector("input[data-test='password-input']")).sendKeys("pepito123");
            Thread.sleep(sleepVal);
            driver.findElement(By.cssSelector("button[data-test='register-button']")).click();
            Thread.sleep(sleepVal);
            driver.findElement(By.cssSelector("button[data-test='sign-up-button']")).click();
            Thread.sleep(sleepVal);
            driver.findElement(By.cssSelector("input[data-test='email-input']")).sendKeys("ignaciozp21@gmail.com");
            Thread.sleep(sleepVal);
            driver.findElement(By.cssSelector("input[data-test='password-input']")).sendKeys("pepito123");
            Thread.sleep(sleepVal);
            driver.findElement(By.cssSelector("button[data-test='register-button']")).click();
            Thread.sleep(sleepVal);
            WebElement campo = driver.findElement(By.cssSelector("input[data-test='password-input']"));
            Thread.sleep(1000);
            campo.clear();
            Thread.sleep(1000);
            driver.findElement(By.cssSelector("input[data-test='password-input']")).sendKeys("pepito123");
            Thread.sleep(sleepVal);
            driver.findElement(By.cssSelector("button[data-test='register-button']")).click();
            Thread.sleep(sleepValLong);
            driver.findElement(By.cssSelector("button[data-test='skill-path-level-0 skill-path-level-skill']")).click();
            Thread.sleep(sleepVal);
            driver.findElement(By.cssSelector("a[data-test='skill-path-state-active skill-path-unit-test-0']")).click();
            Thread.sleep(sleepVal);
            driver.findElement(By.cssSelector("div[data-test='challenge-choice']")).click();
            Thread.sleep(sleepVal);
            driver.findElement(By.cssSelector("button[data-test='player-next']")).click();
            Thread.sleep(sleepValLong);
        }

        @AfterMethod
        public void quitNav() {
            driver.quit();
        }
    }
