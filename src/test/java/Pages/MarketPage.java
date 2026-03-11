package Pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selenide.$;

public class MarketPage {
    private final ElementsCollection citiesList = $$(".c-side-nav__item"),
            cardLocations = $$(".offer-card__location"),
            marketCategories = $$(".market-categories__subcategory.c-link.c-link--text");
    private final SelenideElement cookieCloseButton = $(".c-button.c-button--primary.c-button--standard.c-button--alt-l.u-mobile-100"),
            cookieBanner = $(".c-cookie-banner"),
            goodsType = $(".c-side-nav__item.is-active");

    private String selectedCity, selectedCategory;

    @Step("Open search page")
    public MarketPage openPage() {
        open("/market");
        return this;
    }

    @Step("Hide Cookie Banner")
    public MarketPage hideCookieBanner() {
        if (cookieBanner.is(visible))
            cookieCloseButton.click();
        return this;
    }

    @Step("Select city # {index}")
    public MarketPage selectCityFromList(int index) {
        selectedCity = citiesList.get(index).$(".c-link").getOwnText();
        citiesList.get(index).click();
        return this;
    }

    @Step("Check location selected")
    public MarketPage checkSelectedLocation() {
        cardLocations.first().shouldHave(text(selectedCity));
        return this;
    }

    @Step("Select goods type")
    public MarketPage selectGoodsCategory(int index) {
        selectedCategory = marketCategories.get(index).getOwnText();
        marketCategories.get(index).click();
        return this;
    }

    @Step("Check location selected")
    public MarketPage checkSelectedCategory() {
        goodsType.shouldHave(text(selectedCategory));
        return this;
    }

}
