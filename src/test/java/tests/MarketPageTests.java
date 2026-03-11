package tests;

import Pages.MarketPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.RandomUtils;

import static com.codeborne.selenide.logevents.SelenideLogger.step;

@DisplayName("Tests for Market page")
public class MarketPageTests extends TestBase {
    MarketPage marketPage = new MarketPage();
    int index;

    @Test
    @DisplayName("Select location test")
    public void selectLocationTest() {
        step("Generate random data", () ->
                index = RandomUtils.getRandomCityIndex()
        );
        step("Open page and hide banners", () ->
                marketPage.openPage()
                        .hideCookieBanner()
        );
        step("Set one of city", () ->
                marketPage.selectCityFromList(index)
        );
        step("check selected city in search results", () ->
                marketPage.checkSelectedLocation()
        );
    }

    @Test
    @DisplayName("Select category test")
    public void selectCategoryTest() {
        step("Generate random data", () ->
                index = RandomUtils.getRandomCategoryIndex()
        );
        step("Open page and hide banners", () ->
                marketPage.openPage()
                        .hideCookieBanner()
        );
        step("Select one of category", () ->
                marketPage.selectGoodsCategory(index)
        );
        step("check selected category in search filters", () ->
                marketPage.checkSelectedCategory()
        );
    }
}
