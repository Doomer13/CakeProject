package com.example.jetbrainstest.pages;

import com.example.jetbrainstest.AllureLogger;
import io.qameta.allure.Allure;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.LoggerFactory;

import java.time.Duration;


public class CakeMainWebPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final AllureLogger LOG = new AllureLogger(LoggerFactory.getLogger(CakeMainWebPage.class));

    @FindBy(xpath = "//a[@class='tn-atom']")
    private WebElement orderCakes;

    public CakeMainWebPage(WebDriver driver) {
        this.driver = driver;  // ? Принимаем driver как параметр
        this.wait = new WebDriverWait(this.driver, Duration.ofSeconds(6));  // ? После инициализации driver
        PageFactory.initElements(driver, this);  // ? Правильная инициализация PageFactory
    }

    public String mainPageCheckUrlAfterClickButtonOrderCakes() {
        wait.until(ExpectedConditions.elementToBeClickable(orderCakes)).click();
        LOG.infoWithScreenshot("Фото URL страницы после нажатия кнопки Заказать торты");
        Allure.addAttachment("Current URL", driver.getCurrentUrl());  // ? Дополнительный Allure отчет
        return driver.getCurrentUrl();
    }
}
