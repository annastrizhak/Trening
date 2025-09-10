package org.example;

import org.example.pageobject.ServiceSelectionPage;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MtsByPlaceholderTest {

    private WebDriver driver;
    private WebDriverWait wait;
    private ServiceSelectionPage servicePage;

    // Метод для инициализации драйвера и страницы
    private void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        servicePage = new ServiceSelectionPage(driver, wait);
        driver.get("https://www.mts.by/");
    }

    // Метод для закрытия драйвера
    private void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @ParameterizedTest
    @CsvSource({
            "Услуги связи, Номер телефона",
            "Домашний интернет, Номер лицевого счета",
            "Рассрочка, Номер лицевого счета",
            "Задолженность, Номер лицевого счета"
    })
    @Description("Проверка placeholder'ов для различных услуг")
    public void testPlaceholderForService(String serviceName, String expectedPlaceholder) {
        Allure.step("Запуск теста для услуги: " + serviceName);

        setUp(); // Инициализация перед каждым тестом

        try {
            servicePage.selectService(serviceName);
            Allure.step("Выбрана услуга: " + serviceName);

            String actualPlaceholder = servicePage.getPlaceholderText();
            Allure.step("Получен placeholder: " + actualPlaceholder);

            // Проверка
            org.junit.jupiter.api.Assertions.assertEquals(expectedPlaceholder, actualPlaceholder,
                    "Placeholder для '" + serviceName + "' не совпадает.");

            Allure.step("Проверка placeholder прошла успешно");

        } finally {
            tearDown(); // Закрытие драйвера после каждого теста
        }
    }
}

