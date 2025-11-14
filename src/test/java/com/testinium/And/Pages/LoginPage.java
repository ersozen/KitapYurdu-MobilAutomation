package com.testinium.And.Pages;

import com.testinium.And.PageElement.PageElementModel;
import com.testinium.And.PageElement.TestiniumButton;
import com.testinium.And.PageElement.TestiniumLabel;
import com.testinium.And.PageElement.TestiniumTextBox;
import org.assertj.core.api.Assertions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.asserts.Assertion;

public class LoginPage {
    private static final Logger log = LoggerFactory.getLogger(LoginPage.class);

    private static TestiniumTextBox TXT_Email = new TestiniumTextBox(PageElementModel.selectorNames.XPATH, "(//android.widget.EditText[@resource-id=\"com.mobisoft.kitapyurdu:id/inputEditText\"])[1]");
    public String USER_EMAIL=System.getenv("USER_EMAIL");
    private static TestiniumTextBox TXT_Password = new TestiniumTextBox(PageElementModel.selectorNames.XPATH, "(//android.widget.EditText[@resource-id=\"com.mobisoft.kitapyurdu:id/inputEditText\"])[2]");
    public String USER_PASSWORD=System.getenv("USER_PASSWORD");
    private static TestiniumButton BTN_Login=new TestiniumButton(PageElementModel.selectorNames.ID, "com.mobisoft.kitapyurdu:id/btnLogin");
    private static TestiniumLabel LBL_Email=new TestiniumLabel(PageElementModel.selectorNames.ID,"com.mobisoft.kitapyurdu:id/textViewMail");
    public void loginFillForm(){
        log.info("Hesap bilgileri dolduruluyor...");
        TXT_Email.type("ersinozenn@gmail.com");
        TXT_Password.type("Er.Oz.1504");
    }
    public void loginButtonClick(){
        log.info("Giriş yap butonuna tıklanıyor...");
        BTN_Login.click();
    }
    public void accountCheck(){
        log.info("Hesap girişi kontrol ediliyor...");
        String email=LBL_Email.getElementText();
        Assert.assertEquals(email,"ersinozenn@gmail.com");
    }
}
