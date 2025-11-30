package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class ButtonsPage {
    private SelenideElement buttonsButton =   $("#item-4");
    private ElementsCollection clickMe = $$(".btn.btn-primary");
    private SelenideElement clikMessage =  $("#dynamicClickMessage");

    public void buttonClick() {
        buttonsButton.click();
    }

    public void clickMeButton() {
        clickMe.get(2).click();
    }

    public void controlMessage(String clickMeMessage){
        clikMessage.shouldHave(text(clickMeMessage));

    }
}
