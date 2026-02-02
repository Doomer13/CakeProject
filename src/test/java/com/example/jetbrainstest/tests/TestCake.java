package com.example.jetbrainstest.tests;

import com.example.jetbrainstest.pages.MainWebPage;
import dev.failsafe.internal.util.Assert;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestCake extends BaseTest {

    private MainWebPage mainWebPage;  // ? Только Page Object

    @BeforeEach
    @Override
    @Step("Переход на главную страницу tort-izhevsk.ru")
    public void setUp() {
        super.setUp();
        getDriver().get("https://tort-izhevsk.ru/");
        mainWebPage = new MainWebPage(getDriver());  // ? Передаем driver
    }

    @Test
    @DisplayName("Проверка корректности URL после клика по кнопке Заказать торты")
    public void checkOrderCakesPageUrl() {  // ? Правильное название
        String actualUrl = mainWebPage.mainPageCheckUrlAfterClickButtonOrderCakes();

        Assertions.assertEquals("https://tort-izhevsk.ru/torty-na-zakaz", actualUrl);
    }

    @Test
    @DisplayName("Проверка на кликабельно и прокликивание кнопок со знаком плюс")
    public void checkPlusButton() {
        boolean[] statuses = mainWebPage.checkPlusButton();

        // Проверяем только чётные индексы (0, 2, 4...)
        for (int i = 0; i < statuses.length; i += 2) {
            assertTrue(statuses[i], "Чётная кнопка " + i + " неактивна");
        }
    }
}
