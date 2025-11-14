package com.testinium.And.Pages;

import com.testinium.And.PageElement.PageElementModel;
import com.testinium.And.PageElement.TestiniumTextBox;

public class SearchBoxPage extends TestiniumMasterPage{
    private static TestiniumTextBox BTN_SearchTextBox = new TestiniumTextBox(PageElementModel.selectorNames.ID, "com.mobisoft.kitapyurdu:id/searchEditText");

    public void searchTextBoxInputs(){
        BTN_SearchTextBox.type("Kurk Mantolu Madonna");
    }
}
