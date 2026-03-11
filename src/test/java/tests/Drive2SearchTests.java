package tests;

import Pages.SearchPage;
import org.junit.jupiter.api.*;
import utils.RandomUtils;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.logevents.SelenideLogger.step;

public class Drive2SearchTests extends TestBase {

    SearchPage searchPage = new SearchPage();
    String searchQuerry, brand, model, generation;
    int index;

    @Test
    @DisplayName("Search text test")
    public void searchTest() {
        step("Generate random data", () -> searchQuerry = RandomUtils.getRandomSearchQuerry());
        step("Open page and hide banners", () -> searchPage.openPage().hideCookieBanner());
        step("Search value", () -> searchPage.searchValue(searchQuerry));
        step("check search value", () -> searchPage.checkSearchedValue(searchQuerry));
    }

    @Test
    @DisplayName("Search one of popular query test")
    public void searchPopularQueryTest() {
        step("Generate random data", () -> index = RandomUtils.getRandomSearchQuerryIndex());
        step("Open page and hide banners", () -> searchPage.openPage().hideCookieBanner());
        step("Search popular query", () -> searchPage.selectPopularSearch(index));
        step("check Popular query search", () -> searchPage.popularQuerySearchCheck());

    }

    @Test
    @DisplayName("Adding filter by car test")
    public void addCarFilterTest() {

        step("Generate random data", () -> {
            brand = RandomUtils.getRandomBrand();
            model = RandomUtils.getRandomModel(brand);
            generation = RandomUtils.getRandomGeneration(model);
            searchQuerry = RandomUtils.getRandomSearchQuerry();
        });
        step("Open page and hide banners", () -> searchPage.openPage().hideCookieBanner());
        step("Add car Filter", () -> searchPage.searchValue(searchQuerry).setCarProducer(brand).setCarModelFilter(model).setCarGenerationFilter(generation).addCarFilterSubmitButtonClick());
        step("check adding car filter", () -> searchPage.carFilterCheck(brand + " " + generation));
    }
}
