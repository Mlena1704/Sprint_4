package ru.praktikumservices.qascooter.tests;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import ru.praktikumservices.qascooter.pages.MainPage;
import ru.praktikumservices.qascooter.pages.OrderPage;

@RunWith(Parameterized.class)
    public class OrderTest extends TestForOptim {
        private final String name;
        private final String lastName;
        private final String address;
        private final String stationName;
        private final String phone;
        private final String date;
        private final String period;
        private final String color;
        private final String comment;
        private final String buttonLocation;


        public OrderTest(String buttonLocation, String name,String lastName, String address,String stationName, String phone, String date, String period, String color, String comment){
            this.name = name;
            this.lastName = lastName;
            this.address = address;
            this.stationName = stationName;
            this.phone = phone;
            this.date = date;
            this.period = period;
            this.color = color;
            this.comment = comment;
            this.buttonLocation = buttonLocation;
        }

        @Parameterized.Parameters
        public static Object[][] getOrderData() {
            return new Object[][] {
                    { "top", "Николай", "Иванов", "улица Бассейная", "Лубянка", "89881342056", "25.07.2026", "сутки", "black", "комментарий для курьера_1" },
                    { "down", "Сергей", "Козлов", "улица Шоссейная", "Охотный ряд", "89981349051", "20.07.2026", "двое суток", "grey", "комментарий для курьера_2" },
            };
        }


        @Test
        public void testOrderSuccess() {
            driver.get(BASE_URL);
            MainPage mainPage = new MainPage(driver);
            mainPage.clickCookieButton();
            if ("top".equals(buttonLocation)) {
                mainPage.clickTopOrderButton();
            } else {
                mainPage.scrollToDownOrderButton();
                mainPage.clickDownOrderButton();
            }
            OrderPage orderPage = new OrderPage(driver);
            orderPage.fillFirstForm(name, lastName, address, stationName, phone);
            orderPage.fillSecondForm(date, period, color, comment);
            orderPage.confirmOrder();
            boolean isModalDisplayed = orderPage.isOrderCreatedCreatedModalDisplayed();
            Assert.assertTrue("Окно успешного заказа не появилось!", isModalDisplayed);

        }

    }

