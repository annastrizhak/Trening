package org.example.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ServiceSelectionPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Локатор для выпадающего списка услуг
    @FindBy(id = "pay")
    private WebElement serviceDropdown;

    // Общая кнопка "Продолжить"
    @FindBy(css = "button.button__default[type='submit']")
    private WebElement continueButton;

    // --- Локаторы для cookie banner ---
    private By cookieBanner = By.cssSelector("div.cookie.show");
    private By acceptCookieButton = By.id("cookie-agree");

    public ServiceSelectionPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public void selectService(String serviceName) {
        closeCookieBanner();
        Select dropdown = new Select(serviceDropdown);
        dropdown.selectByVisibleText(serviceName);
    }

    public void clickContinueButton() {
        continueButton.click();
    }

    private void closeCookieBanner() {
        if (!driver.findElements(cookieBanner).isEmpty()) {
            driver.findElement(acceptCookieButton).click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(cookieBanner));
        }
    }

    // --- Методы для проверки placeholder'ов ---
    // Услуги связи
    public void checkCommunicationPlaceholders() {
        checkPlaceholder("#connection-phone", "Номер телефона");
        checkPlaceholder("#connection-sum", "Сумма");
        checkPlaceholder("#connection-email", "E-mail для отправки чека");
    }

    // Домашний интернет
    public void checkInternetPlaceholders() {
        checkPlaceholder("#internet-phone", "Номер абонента");
        checkPlaceholder("#internet-sum", "Сумма");
        checkPlaceholder("#internet-email", "E-mail для отправки чека");
    }

    // Рассрочка
    public void checkInstalmentPlaceholders() {
        checkPlaceholder("#score-instalment", "Номер счета на 44");
        checkPlaceholder("#instalment-sum", "Сумма");
        checkPlaceholder("#instalment-email", "E-mail для отправки чека");
    }

    // Задолженность
    public void checkArrearsPlaceholders() {
        checkPlaceholder("#score-arrears", "Номер счета на 2073");
        checkPlaceholder("#arrears-sum", "Сумма");
        checkPlaceholder("#arrears-email", "E-mail для отправки чека");
    }
    private void checkPlaceholder(String cssSelector, String expectedText) {
        WebElement inputField = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(cssSelector))
        );
        String actualPlaceholder = inputField.getAttribute("placeholder");
        assertEquals(expectedText, actualPlaceholder, "Placeholder для селектора '" + cssSelector + "' не совпадает.");
    }
}

