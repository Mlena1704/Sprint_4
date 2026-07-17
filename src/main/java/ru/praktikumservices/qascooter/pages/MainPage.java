package ru.praktikumservices.qascooter.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MainPage {
    private WebDriver driver;
    private By topOrderButton = By.xpath(".//div[contains(@class, 'Header')]//button[text()='Заказать']");
    private By downOrderButton = By.xpath(".//div[contains(@class, 'Home_F')]//button[text()='Заказать']");
    private final By cookieButton = By.id("rcc-confirm-button");

    public MainPage(WebDriver driver) {

        this.driver = driver;
    }

    public void clickCookieButton() {
        WebElement element = driver.findElement(cookieButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    public void clickTopOrderButton() {
        driver.findElement(topOrderButton).click();
    }


    public void scrollToDownOrderButton() {
        WebElement element = driver.findElement(downOrderButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void clickDownOrderButton() {

        driver.findElement(downOrderButton).click();
    }

    public void clickAccordionHeading(int index) {
        WebElement faqSection = new WebDriverWait(driver, 10)
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//div[text()='Вопросы о важном']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", faqSection);
        By headingLocator = By.id("accordion__heading-" + index);
        WebElement element = new WebDriverWait(driver, 10)
                .until(ExpectedConditions.elementToBeClickable(headingLocator));
        element.click();
    }

    public String getAccordionPanelText(int index) {
        By panelLocator = By.id("accordion__panel-" + index);
        WebElement panelElement = new WebDriverWait(driver, 5)
                .until(ExpectedConditions.visibilityOfElementLocated(panelLocator));
        return panelElement.getText();
    }

}


