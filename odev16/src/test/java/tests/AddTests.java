package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AddPage;

import static com.codeborne.selenide.Selenide.open;

public class AddTests {

    AddPage page = new AddPage();

    @Test(priority = 1)
    public void addButtonClick() {
        open("https://demoqa.com/webtables");
        page.newRecordPage();
    }

    @Test(priority = 2)
    public void userInfo(){
        page.NewRecordInfo(
                "ali",
                "yılmaz",
                "ali_yilmaz@hotmail.com",
                15,
                190000,
                "IT");

        Assert.assertTrue(page.getTableText().contains("ali"),
                "Kayıt tabloya eklenmedi!");
    }

    @Test(priority = 3)
    public void editUser(){
        page.editRecord("alicann");

        Assert.assertTrue(page.getTableText().contains("alicann"),
                "Kayıt güncellenmedi!");
    }
}
