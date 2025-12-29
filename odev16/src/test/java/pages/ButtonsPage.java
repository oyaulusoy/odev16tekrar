package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class ButtonsPage {

    private SelenideElement buttonsButton = $("#item-4");
    private ElementsCollection clickMe = $$(".btn.btn-primary");
    private SelenideElement clickMessage = $("#dynamicClickMessage");

    public void buttonClick() {
        buttonsButton.click();
    }

    public void clickMeButton() {
        $("button.btn-primary:not(#doubleClickBtn):not(#rightClickBtn)").click();
    }

    public void controlMessage(String clickMeMessage) {
        clickMessage.shouldHave(text(clickMeMessage));
    }
}
