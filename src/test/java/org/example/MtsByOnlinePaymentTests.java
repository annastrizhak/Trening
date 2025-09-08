package org.example;

import org.example.BaseTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Assertions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class MtsByOnlinePaymentTests extends BaseTest {

    @Test
    public void testPaymentFormTitle() {
        System.out.println("--- Starting testPaymentFormTitle ---");
        By formTitleLocator = By.cssSelector("div.pay__wrapper h2");
        WebElement formTitle = wait.until(webDriver -> webDriver.findElement(formTitleLocator));
        String actualTitle = formTitle.getText().replaceAll("\\s+", " ").trim();
        String expectedTitle = "Онлайн пополнение без комиссии";
        assertEquals(expectedTitle, actualTitle);
        System.out.println("SUCCESS: Verified form title is '" + actualTitle + "'.");
        System.out.println("--- Finished testPaymentFormTitle ---");
    }

    @Test
    public void testPaymentLogosPresence() {
        System.out.println("--- Starting testPaymentLogosPresence ---");

        By logosContainerLocator = By.cssSelector("div.pay__partners");
        WebElement logosContainer = wait.until(webDriver -> webDriver.findElement(logosContainerLocator));
        assertTrue(logosContainer.isDisplayed(), "Logos container is not displayed.");
        System.out.println("Logos container is present and displayed.");

        By logoItemsLocator = By.cssSelector("div.pay__partners ul li");
        List<WebElement> logoItems = wait.until(webDriver -> webDriver.findElements(logoItemsLocator));

        assertTrue(logoItems.size() > 0, "No logo items found within the container.");
        assertEquals(5, logoItems.size(), "The number of payment logos is not as expected.");
        System.out.println("Found " + logoItems.size() + " payment logo items as expected.");

        for (int i = 0; i < logoItems.size(); i++) {
            WebElement logoItem = logoItems.get(i);
            WebElement imgElement = logoItem.findElement(By.tagName("img"));
            assertTrue(imgElement.isDisplayed(), "Logo image #" + (i + 1) + " is not displayed.");
        }
        System.out.println("All logo images are displayed.");

        System.out.println("--- Finished testPaymentLogosPresence ---");
    }

    @Test
    public void testMoreAboutServiceLink() {
        System.out.println("--- Starting testMoreAboutServiceLink ---");

        By linkLocator = By.cssSelector("a[href='/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/']");
        WebElement linkElement = wait.until(webDriver -> webDriver.findElement(linkLocator));
        assertTrue(linkElement.isDisplayed(), "The 'More about service' link is not displayed.");
        System.out.println("Found and verified the 'More about service' link is displayed.");

        linkElement.click();
        System.out.println("Clicked on the 'More about service' link.");

        String expectedUrl = "https://www.mts.by/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/";
        wait.until(webDriver -> {
            String currentUrl = webDriver.getCurrentUrl();
            System.out.println("Current URL after click: " + currentUrl);
            return currentUrl.equals(expectedUrl);
        });
        System.out.println("SUCCESS: Navigated to the correct URL.");

        System.out.println("--- Finished testMoreAboutServiceLink ---");
    }

    @Test
    public void testFormSubmission() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebDriverWait iframeWait = new WebDriverWait(driver, Duration.ofSeconds(30)); // Увеличил время ожидания

        // --- ШАГ 1: Заполнение формы ---
        WebElement phoneInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input#connection-phone")));
        phoneInput.clear();
        phoneInput.sendKeys("297777777");

        WebElement sumInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input#connection-sum")));
        sumInput.clear();
        sumInput.sendKeys("10");

        // --- ШАГ 2: Клик по кнопке "Продолжить" ---
        WebElement continueButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Продолжить']")));
        continueButton.click();

        // --- ШАГ 3: Проверка открытия iframe ---
        // Ожидаем появления КОНТЕЙНЕРА iframe
        WebElement iframeContainer = iframeWait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("div.bepaid-app__container")));

        // Проверяем, что КОНТЕЙНЕР стал видимым
        assertTrue(iframeContainer.isDisplayed(), "Контейнер iframe не виден на странице.");

        // Находим iframe внутри контейнера
        WebElement iframeElement = iframeContainer.findElement(By.tagName("iframe"));

        // Проверяем его атрибут src
        String expectedSrc = "https://checkout.bepaid.by/widget_v2/index.html";
        String actualSrc = iframeElement.getAttribute("src");
        assertEquals(expectedSrc, actualSrc, "Атрибут src iframe не соответствует ожидаемому.");

        // Вывод: Тест подтверждает, что после клика по кнопке "Продолжить"
        // на странице появляется видимый контейнер 'div.bepaid-app__container' с iframe внутри.
    }
}