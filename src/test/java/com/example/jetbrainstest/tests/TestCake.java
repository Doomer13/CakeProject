package com.example.jetbrainstest.tests;

import com.example.jetbrainstest.pages.CakeMainWebPage;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

public class TestCake extends BaseTest {

    private CakeMainWebPage cakeMainWebPage;  // ? Только Page Object

    @BeforeEach
    @Override
    @Step("Переход на главную страницу tort-izhevsk.ru")
    public void setUp() {
        super.setUp();
        getDriver().get("https://tort-izhevsk.ru/");
        cakeMainWebPage = new CakeMainWebPage(getDriver());  // ? Передаем driver
    }

    @Test
    @DisplayName("Проверка корректности URL после клика по кнопке Заказать торты")
    public void checkOrderCakesPageUrl() {  // ? Правильное название
        String actualUrl = cakeMainWebPage.mainPageCheckUrlAfterClickButtonOrderCakes();

        Assertions.assertEquals("https://tort-izhevsk.ru/torty-na-zakaz", actualUrl);
    }
}
