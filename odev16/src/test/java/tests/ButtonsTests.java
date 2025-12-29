package tests;

import org.testng.annotations.Test;
import pages.ButtonsPage;
import static com.codeborne.selenide.Selenide.*;


public class ButtonsTests {
    ButtonsPage buttonsPage = new ButtonsPage();

    @Test
    public void setButtonsPage() {
        open("https://demoqa.com/elements");
        buttonsPage.buttonClick();


    }
    public void clikMePage(){
        buttonsPage.clickMeButton();
    }

    public void messageControl(){
        buttonsPage.controlMessage("You have done a dynamic click");
        System.out.println("---TEST BAŞARILI---"  ); //burayı bir türlü yazdıramadım hocam :)

    }
}
