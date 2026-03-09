package Pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SearchPage {
    private final SelenideElement searchInput = $("[type=search]"),
            submitButton = $("[type=submit]"),
            filterSubmitButton = $(".y-form-item.o-group"),
            cookieCloseButton = $(".c-button.c-button--primary.c-button--standard.c-button--alt-l.u-mobile-100"),
            cookieBanner = $(".c-cookie-banner");
    private final ElementsCollection interestingSearch = $$(".x-form__item");
    private String popularSearchQuery;
    @Step("Open search page")
    public SearchPage openPage() {
        open("/search");
        return this;
    }

    @Step("Hide Cookie Banner")
    public SearchPage hideCookieBanner() {
        if(cookieBanner.is(visible))
            cookieCloseButton.click();
        return this;
    }

    @Step("Search {{value}}")
    public SearchPage searchValue(String value){
        searchInput.setValue(value);
        submitButton.click();
        return this;
    }

    @Step("Check that {value} was searched")
    public SearchPage checkSearchedValue(String value){
        assertEquals(value,searchInput.getValue());
        return this;
    }

    @Step("Select popular search #{index}")
    public SearchPage selectPopularSearch(int index){
        popularSearchQuery = interestingSearch.get(index).getText();
        interestingSearch.get(index).click();
        return this;
    }

    @Step("Check that one of popular search is searched")
    public SearchPage popularQuerySearchCheck(){
        assertEquals(popularSearchQuery,searchInput.getValue());
        return this;
    }
}
