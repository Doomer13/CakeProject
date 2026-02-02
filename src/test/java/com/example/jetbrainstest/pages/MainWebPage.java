package com.example.jetbrainstest.pages;

import com.example.jetbrainstest.AllureLogger;



import io.qameta.allure.Allure;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.List;


public class MainWebPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final AllureLogger LOG = new AllureLogger(LoggerFactory.getLogger(MainWebPage.class));

    @FindBy(xpath = "//a[@class='tn-atom']")
    private WebElement orderCakes;

    @FindBy(xpath = "// span [@class = 't585__lines']")
    private List<WebElement> plusButtons;



    public MainWebPage(WebDriver driver) {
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

    public boolean[] checkPlusButton() {
        boolean[] results = new boolean[plusButtons.size()];
        int index = 0;

        for (WebElement plus : plusButtons) {
            results[index] = plus.isEnabled();

            if (index % 2 != 0 && plus.isEnabled()) {  // каждый второй
                ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].scrollIntoView({block: 'center'});", plus);

                // ? Try-catch для sleep
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();  // восстанавливаем статус
                }

                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", plus);
            }
            index++;
        }
        return results;
    }


}
