package ru.praktikumservices.qascooter.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OrderPage {

    private final WebDriver driver;
    // first page of order
    private final By nameInput = By.xpath(".//input[@placeholder='* Имя']");
    private final By lastNameInput = By.xpath(".//input[@placeholder='* Фамилия']");
    private final By addressInput = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By metroStInput = By.className("select-search__input");
    private final By phoneNumInput = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    private final By nextButton = By.xpath(".//button[text()='Далее']");
    // second page of order
    private final By rentHeader = By.className("Order_Header__BZXOb");
    private final By whenInput = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    private final By rentInput = By.className("Dropdown-control");
    private final By commentInput = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    private By orderFormButton = By.cssSelector(".Button_Button__ra12g.Button_Middle__1CSJM");
    private final By confirmOrderButton = By.xpath(".//button[text()='Да']");
    private final By orderModalHeader = By.className("Order_ModalHeader__3FDaJ");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillFirstForm(String name, String lastName, String address, String stationName, String phone) {
        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(addressInput).sendKeys(address);
        driver.findElement(metroStInput).click();
        driver.findElement(metroStInput).sendKeys(stationName);
        String metroOptionXpath = String.format(".//div[@class='select-search__select']//*[text()='%s']", stationName);
        driver.findElement(By.xpath(metroOptionXpath)).click();
        driver.findElement(phoneNumInput).sendKeys(phone);
        driver.findElement(nextButton).click();
    }

    public void fillSecondForm(String date, String period,String color, String comment) {
        driver.findElement(whenInput).sendKeys(date);
        driver.findElement(rentHeader).click();
        driver.findElement(rentInput).click();
        By periodOption = By.xpath(".//div[@class='Dropdown-menu']/div[text()='" + period + "']");
        driver.findElement(periodOption).click();
        driver.findElement(By.id(color)).click();
        driver.findElement(commentInput).sendKeys(comment);
        driver.findElement(orderFormButton).click();

    }

    public void confirmOrder() {
        WebElement element = new WebDriverWait(driver, 8)
                .until(ExpectedConditions.visibilityOfElementLocated(confirmOrderButton));
        element.click();
    }

    public boolean isOrderCreatedCreatedModalDisplayed() {
        WebElement element = new WebDriverWait(driver, 8)
                .until(ExpectedConditions.visibilityOfElementLocated(orderModalHeader));
        return element.getText().contains("Заказ оформлен");
        }

}
