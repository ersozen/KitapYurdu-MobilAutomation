Feature: Mobil Uygulama Test Senaryoları
  Background: Mobil uygulamada temel test senaryolarının çalışması

  @tag1 @tag2
  Scenario: KY_TC001_Mobil_Login Kayıtlı Kullanıcının Giriş Yapma Senaryosu
    Given Hesabım butonuna tıklanır.
    And E-posta ve şifre bilgileri girilir.
    And Giriş Yap butonuna tıklanır.
    Then Giriş yapılma işlemi doğrulanır.
  @tag3
  Scenario: KY_TC003_Mobil_Basket Anasayfa Üzerinden Seçilen Kitabın Sepete Eklenme Senaryosu
    Given Hesabım butonuna tıklanır.
    And E-posta ve şifre bilgileri girilir.
    And Giriş Yap butonuna tıklanır.
    And Ana sayfadaki ilk kitaba tıklanır.

  @tag4
  Scenario: KY_TC002_Mobil_List Search Bar ile Kitap Aratıldığında Listelenme Senaryosu
    Given Arama butonuna tıklanır
    And Kurk Mantolu Madonna yazılır