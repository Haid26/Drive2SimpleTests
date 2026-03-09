package tests;

import Pages.SearchPage;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.logevents.SelenideLogger.step;

public class Drive2SearchTests extends TestBase {

    SearchPage searchPage = new SearchPage();

    @Test
    @DisplayName("Search text test")
    public void searchTest() {
        step("Open page and hide banners", () ->
                searchPage.openPage()
                        .hideCookieBanner()
        );
        step("Search value", () ->
                searchPage.searchValue("test")
        );
        step("check search value", () ->
                searchPage.checkSearchedValue("test")
        );
    }

    @Test
    @DisplayName("Search one of popular query test")
    public void searchPopularQueryTest(){
        step("Open page and hide banners", ()->
                searchPage.openPage()
                        .hideCookieBanner()
        );
        step("Search popular query",()->
                searchPage.selectPopularSearch(3)
        );
        step("check Popular query search", ()->
                searchPage.popularQuerySearchCheck()
        );

    }
}
