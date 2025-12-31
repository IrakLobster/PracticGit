import Manager.DriverManager;
import Manager.PageManager;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


@DisplayName("Проверка какой то галимой хуиты")
public class TestClass {

    private static PageManager pageManager = PageManager.getPageManager();

    @BeforeAll
    public static void configTest(){
        DriverManager.getDriverManager();
    }

    @Test
    @DisplayName("Галимая хуйня")
    public void test() {
        pageManager.getMainPage()
                .openCatalog()
                .chooseCategory("Серверное оборудование");
    }
}
