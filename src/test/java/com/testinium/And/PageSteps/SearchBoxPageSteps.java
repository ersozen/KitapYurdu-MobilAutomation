package com.testinium.And.PageSteps;

import com.testinium.And.Pages.SearchBoxPage;
import io.cucumber.java.en.And;

public class SearchBoxPageSteps {
    SearchBoxPage searchBoxPage = new SearchBoxPage();
    @And("Kurk Mantolu Madonna yazılır")
    public void searchButtonClicked(){
        searchBoxPage.searchTextBoxInputs();
    }
}
