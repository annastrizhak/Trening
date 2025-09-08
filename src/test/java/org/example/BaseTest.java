// BaseTest.java
package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        System.out.println("--- Starting BaseTest setup ---");
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-search-engine-choice-screen");
        options.addArguments("--start-maximized");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://www.mts.by/");

        // Проверка заголовка страницы
        String title = driver.getTitle();
        System.out.println("Page title is: " + title);

        // Закрытие баннера с куками с улучшенной логикой
        closeCookieConsentBanner();

        System.out.println("--- Finished BaseTest setup ---");
    }

    private void closeCookieConsentBanner() {
        try {
            // Ожидаем появления баннера в DOM
            WebElement cookieBanner = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("cookie-agree")));
            // Затем ожидаем, пока он станет кликабельным (видимым и активным)
            wait.until(ExpectedConditions.elementToBeClickable(cookieBanner));
            cookieBanner.click();
            System.out.println("Cookie consent banner closed.");
        } catch (Exception e) {
            System.out.println("Cookie consent banner not found or already closed. Exception: " + e.getMessage());
            // Альтернативный способ: выполнить клик через JavaScript, если стандартный не работает
            try {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("document.getElementById('cookie-agree').click();");
                System.out.println("Cookie consent banner closed via JavaScript.");
            } catch (Exception jsEx) {
                System.out.println("Failed to close cookie banner via JavaScript too. It might not exist. Exception: " + jsEx.getMessage());
            }
        }
    }

    @AfterEach
    public void tearDown() {
        System.out.println("--- Starting BaseTest teardown ---");
        if (driver != null) {
            driver.quit();
        }
        System.out.println("--- Finished BaseTest teardown ---");
    }
}
