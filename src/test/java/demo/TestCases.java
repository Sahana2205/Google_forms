package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
        ChromeDriver driver;

        /*
         * TODO: Write your tests here with testng @Test annotation.
         * Follow `testCase01` `testCase02`... format or what is provided in
         * instructions
         */

        /*
         * Do not change the provided methods unless necessary, they will help in
         * automation and assessment
         */
        @BeforeTest
        public void startBrowser() {
                System.setProperty("java.util.logging.config.file", "logging.properties");

                // NOT NEEDED FOR SELENIUM MANAGER
                // WebDriverManager.chromedriver().timeout(30).setup();

                ChromeOptions options = new ChromeOptions();
                LoggingPreferences logs = new LoggingPreferences();

                logs.enable(LogType.BROWSER, Level.ALL);
                logs.enable(LogType.DRIVER, Level.ALL);
                options.setCapability("goog:loggingPrefs", logs);
                options.addArguments("--remote-allow-origins=*");

                System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

                driver = new ChromeDriver(options);

                driver.manage().window().setSize(new Dimension(1920, 1080));
        }

        @Test
        public void testCase01() throws InterruptedException {
                System.out.println("Start Test Case:testCase01");

                driver.get(
                                "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

                // Name
                WebElement name = wait.until(ExpectedConditions.visibilityOfElementLocated(
                                By.xpath("(//input[@class='whsOnd zHQkBf'])[1]")));
                name.sendKeys("Crio Learner");

                // Reason
                WebElement reasonField = driver.findElement(By.xpath("//textarea[@jsname='YPqjbf']"));
                long epoch = System.currentTimeMillis() / 1000;
                reasonField.sendKeys("I want to be the best QA Engineer! " + epoch);

                // Experience
                WebElement expRadio = driver.findElement(By.xpath("//div[@role='radio' and @aria-label='3 - 5']"));
                expRadio.click();

                // Skills
                driver.findElement(By.xpath("//div[@role='checkbox' and @aria-label='Java']")).click();
                driver.findElement(By.xpath("//div[@role='checkbox' and @aria-label='Selenium']")).click();
                driver.findElement(By.xpath("//div[@role='checkbox' and @aria-label='TestNG']")).click();

                WebElement chooseDropdown = wait.until(ExpectedConditions.elementToBeClickable(
                                By.xpath("//span[contains(text(), 'Choose')]")));
                chooseDropdown.click();

                Thread.sleep(3000);

                WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
                                By.xpath("//div[@role='option']//span[text()='Ms']")));
                option.click();

                // Date
                LocalDate sevenDaysAgo = LocalDate.now().minusDays(7);
                String formattedDate = sevenDaysAgo.format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
                WebElement dateField = driver.findElement(By.xpath("//input[@type='date']"));
                dateField.sendKeys(formattedDate);

                // Time
                WebElement hourField = driver.findElement(By.xpath("//input[@aria-label='Hour']"));
                WebElement minuteField = driver.findElement(By.xpath("//input[@aria-label='Minute']"));
                hourField.sendKeys("07");
                minuteField.sendKeys("30");

                WebElement submitButton = driver
                                .findElement(By.xpath("//span[text()='Submit']/ancestor::div[@role='button']"));
                submitButton.click();

                // Wait for confirmation page or message
                wait.until(ExpectedConditions.or(
                                ExpectedConditions.urlContains("formResponse"),
                                ExpectedConditions.visibilityOfElementLocated(
                                                By.xpath("//*[contains(text(),'Thanks for your response')]"))));

                // Read the final confirmation message
                WebElement confirmationMessage = wait.until(
                                ExpectedConditions.visibilityOfElementLocated(
                                                By.xpath("//*[contains(text(),'Thanks for your response')]")));

                String msg = confirmationMessage.getText();
                System.out.println("Confirmation Message: " + msg);

                // Validate message
                if (msg.contains("Thanks for your response")) {
                        System.out.println("Google Form submitted successfully!");
                } else {
                        System.out.println("Unexpected confirmation message!");
                }

                System.out.println("End Test Case:testCase01");

        }

        @AfterTest
        public void endTest() {
                driver.close();
                driver.quit();

        }
}
