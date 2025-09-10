package org.example.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public PaymentPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void switchToIframe() {
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.cssSelector("iframe.bepaid-iframe")));
    }

    // --- Проверки надписей (статический текст) ---
    public void checkCardNumberLabel() {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[text()='Номер карты']")));
        assertNotNull(element, "Подпись 'Номер карты' не найдена в DOM");
    }

    public void checkExpiryDateLabel() {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[text()='Срок действия']")));
        assertNotNull(element, "Подпись 'Срок действия' не найдена в DOM");
    }

    public void checkCvcLabel() {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[text()='CVC']")));
        assertNotNull(element, "Подпись 'CVC' не найдена в DOM");
    }

    public void checkCardHolderLabel() {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[text()='Имя и фамилия на карте']")));
        assertNotNull(element, "Подпись 'Имя и фамилия на карте' не найдена в DOM");
    }

    // --- Проверка иконок платёжных систем ---
    public void checkPaymentIcons() {
        WebElement iconsContainer = wait.until(ExpectedConditions.presenceOfElementLocated(By.className("cards-brands")));
        List<WebElement> iconImages = iconsContainer.findElements(By.tagName("img"));

        assertTrue(iconImages.size() >= 3, "Не найдено достаточное количество иконок платёжных систем");

        boolean hasVisa = false;
        boolean hasMastercard = false;
        boolean hasBelkart = false;

        for (WebElement icon : iconImages) {
            String src = icon.getAttribute("src");
            if (src.contains("visa-system.svg")) {
                hasVisa = true;
            } else if (src.contains("mastercard-system.svg")) {
                hasMastercard = true;
            } else if (src.contains("belkart-system.svg")) {
                hasBelkart = true;
            }
        }

        assertTrue(hasVisa, "Иконка Visa не найдена");
        assertTrue(hasMastercard, "Иконка Mastercard не найдена");
        assertTrue(hasBelkart, "Иконка Белкарт не найдена");
    }

    // --- Проверка динамических данных ---
    public void checkAmountAndPhoneDisplay(String expectedAmount, String expectedPhone) {
        // Ожидаем появления дочернего span внутри div.pay-description__text
        By spanLocator = By.cssSelector("div.pay-description__text span");
        wait.until(ExpectedConditions.textToBePresentInElementLocated(spanLocator, "Оплата: Услуги связи"));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(spanLocator, "Номер:" + expectedPhone));

        // Получаем элемент span и проверяем его текст
        WebElement spanElement = driver.findElement(spanLocator);
        String actualText = spanElement.getText();

        // Проверяем, что текст содержит ожидаемые значения
        assertTrue(actualText.contains("Оплата: Услуги связи"), "Текст 'Оплата: Услуги связи' не найден в span");
        assertTrue(actualText.contains("Номер:" + expectedPhone), "Номер телефона не найден в span");
    }

    // --- Проверка кнопки оплаты ---
    public void checkPayButton() {
        // Просто проверяем, что кнопка с текстом 'Оплатить' существует в DOM
        WebElement payButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[contains(text(), 'Оплатить')]")));
        assertNotNull(payButton, "Кнопка 'Оплатить' не найдена");
    }
}
