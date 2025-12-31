package Manager;

import Page.MainPage;

public class PageManager {

    private static PageManager pageManager;
    private static MainPage mainPage;

    private PageManager(){};

    public static PageManager getPageManager() {
        if (pageManager == null) pageManager= new PageManager();
        return pageManager;
    }

    public MainPage getMainPage() {
        if (mainPage == null) mainPage= new MainPage();
        return mainPage;
    }
}
