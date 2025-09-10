package org.example;

import org.example.pageobject.MainPage;
import org.example.pageobject.PaymentPage;
import org.junit.jupiter.api.*;
import io.qameta.allure.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MtsByOnlinePaymentTests {

    private static WebDriver driver;
    private static WebDriverWait wait;
    private MainPage mainPage;
    private PaymentPage paymentPage;

    @BeforeAll
    public static void setUpAll() {
        // Настройка системного свойства для Allure, чтобы он знал, где брать скриншоты
        System.setProperty("allure.results.directory", "allure-results");
    }

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        mainPage = new MainPage(driver, wait);
        paymentPage = new PaymentPage(driver, wait);
        driver.get("https://www.mts.by/");
    }

    @Test
    @DisplayName("Проверка элементов формы оплаты")
    @Description("Тест проверяет статические надписи, иконки, динамически отображаемые данные и кнопку оплаты.")
    public void testStaticAndDynamicElements() {
        // Действия на главной странице
        mainPage.enterPhoneNumber();
        Allure.step("Введен номер телефона");

        mainPage.enterAmount();
        Allure.step("Введена сумма");

        mainPage.clickPaymentButton();
        Allure.step("Кнопка 'Продолжить' нажата");

        // Проверки на странице оплаты
        paymentPage.switchToIframe();
        Allure.step("Переключение в iframe оплаты");

        paymentPage.checkCardNumberLabel();
        Allure.step("Проверка надписи 'Номер карты'");

        paymentPage.checkExpiryDateLabel();
        Allure.step("Проверка надписи 'Срок действия'");

        paymentPage.checkCvcLabel();
        Allure.step("Проверка надписи 'CVC'");

        paymentPage.checkCardHolderLabel();
        Allure.step("Проверка надписи 'Имя и фамилия на карте'");

        paymentPage.checkPaymentIcons();
        Allure.step("Проверка иконок платёжных систем");

        paymentPage.checkAmountAndPhoneDisplay("100.00", "375297777777");
        Allure.step("Проверка отображения суммы и номера телефона");

        paymentPage.checkPayButton();
        Allure.step("Проверка наличия кнопки 'Оплатить'");

        // Делаем скриншот в конце теста для отчета
        byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        Allure.getLifecycle().addAttachment("Скриншот после теста", "image/png", "png", screenshot);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

