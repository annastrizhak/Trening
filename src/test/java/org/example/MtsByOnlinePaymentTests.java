package org.example;

import org.example.pageobject.MainPage;
import org.example.pageobject.PaymentPage;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MtsByOnlinePaymentTests {

    private static WebDriver driver;
    private static WebDriverWait wait;
    private MainPage mainPage;
    private PaymentPage paymentPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        mainPage = new MainPage(driver, wait);
        paymentPage = new PaymentPage(driver, wait);
        driver.get("https://www.mts.by/");
    }

    @Test
    public void testStaticAndDynamicElements() {
        // Действия на главной странице
        mainPage.enterPhoneNumber();
        mainPage.enterAmount();
        mainPage.clickPaymentButton();

        // Проверки на странице оплаты
        paymentPage.switchToIframe();
        paymentPage.checkCardNumberLabel();
        paymentPage.checkExpiryDateLabel();
        paymentPage.checkCvcLabel();
        paymentPage.checkCardHolderLabel();
        paymentPage.checkPaymentIcons();
        paymentPage.checkAmountAndPhoneDisplay("100.00", "375297777777");
        paymentPage.checkPayButton();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
