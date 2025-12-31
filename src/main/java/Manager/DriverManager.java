package Manager;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.qameta.allure.selenide.AllureSelenide;

public class DriverManager {

    private static DriverManager driverManager;

    private DriverManager(){}

    public static DriverManager getDriverManager(){
        if(driverManager == null) driverManager = new DriverManager();
        driverManager.configDriver();
        return driverManager;
    }


    private void configDriver(){
        System.setProperty("webdriver.chrome.driver", "src/main/resources/driver/chromedriver143.0.7499.42");
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true)
                .includeSelenideSteps(true)
        );
        Configuration.browser = "chrome";
        Configuration.screenshots= true;
        Configuration.holdBrowserOpen = true;
        Configuration.pageLoadTimeout = 10000;
        Configuration.headless = true;
        Configuration.browserSize = "1920x1080";
        Configuration.reportsFolder = "target/reports";
        Selenide.open("https://www.regard.ru/");

    }

}
