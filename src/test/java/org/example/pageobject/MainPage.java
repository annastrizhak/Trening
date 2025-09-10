package org.example.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(css = "input[placeholder='Номер телефона']")
    private WebElement phoneNumberInput;

    @FindBy(css = "input[placeholder='Сумма']")
    private WebElement amountInput;

    @FindBy(xpath = "//button[text()='Продолжить']")
    private WebElement paymentButton;

    // --- Локаторы для cookie banner ---
    private By cookieBanner = By.cssSelector("div.cookie.show");
    // Используем ID для надёжности
    private By acceptCookieButton = By.id("cookie-agree");

    public MainPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public void enterPhoneNumber() {
        phoneNumberInput.sendKeys("297777777");
    }

    public void enterAmount() {
        amountInput.sendKeys("100");
    }

    public void clickPaymentButton() {
        closeCookieBanner();
        paymentButton.click();
    }

    private void closeCookieBanner() {
        if (!driver.findElements(cookieBanner).isEmpty()) {
            // Кликаем по кнопке "Принять"
            driver.findElement(acceptCookieButton).click();
            // Ждём, пока баннер станет невидимым
            wait.until(ExpectedConditions.invisibilityOfElementLocated(cookieBanner));
        }
    }
}

