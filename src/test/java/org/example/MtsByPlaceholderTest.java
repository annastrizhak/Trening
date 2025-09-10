package org.example;

import org.example.pageobject.ServiceSelectionPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MtsByPlaceholderTest {

    private WebDriver driver;
    private WebDriverWait wait;
    private ServiceSelectionPage servicePage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        servicePage = new ServiceSelectionPage(driver, wait);
        driver.get("https://www.mts.by/");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"Услуги связи", "Домашний интернет", "Рассрочка", "Задолженность"})
    public void testPayForCommunication(String optionText) throws InterruptedException {
        // 1. Выбрать опцию
        servicePage.selectService(optionText);

        // 2. Кликнуть по кнопке "Продолжить"
        servicePage.clickContinueButton();

        // 3. Проверить placeholder'ы в зависимости от выбранной опции
        switch (optionText) {
            case "Услуги связи":
                servicePage.checkCommunicationPlaceholders();
                break;
            case "Домашний интернет":
                servicePage.checkInternetPlaceholders();
                break;
            case "Рассрочка":
                servicePage.checkInstalmentPlaceholders();
                break;
            case "Задолженность":
                servicePage.checkArrearsPlaceholders();
                break;
            default:
                throw new IllegalArgumentException("Неизвестная опция оплаты: " + optionText);
        }
    }
}
