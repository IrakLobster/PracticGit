package Page;

import Manager.DriverManager;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;

import java.io.ByteArrayInputStream;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class MainPage {

    DriverManager driverManager = DriverManager.getDriverManager();

    SelenideElement catalogButton = $("button[class='Button_button__GeQ2O Button_large__FQoDr Button_primaryRed__SwkFE NavigationBar_burgerButton__PDGsX'");
    ElementsCollection catalogItem = $$(By.className("Catalog_mainCategoryName__xzGxz"));

    @Step("Открыть каталог")
    public MainPage openCatalog(){
        catalogButton.click();
        takeScreenshot("Step 1");
        return this;
    }

    @Step("Выбираем категорию товаров {categoryName}")
    public MainPage chooseCategory(String categoryName){
        for(SelenideElement e : catalogItem){
            if(e.getText().equalsIgnoreCase(categoryName)){
                e.hover();
                break;
            }
        }

        takeScreenshot("Step 2");

        return this;
    }

    private void takeScreenshot(String name) {
        Allure.addAttachment(name, new ByteArrayInputStream(Selenide.screenshot(OutputType.BYTES)));
    }
}
