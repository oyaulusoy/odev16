package tests;

import org.testng.annotations.Test;
import pages.AddPage;

import static com.codeborne.selenide.Selenide.open;

public class AddTests {
    AddPage loginset = new AddPage();

    @Test
    public void addButtonClick()
    {
        open("https://demoqa.com/webtables");
        loginset.newRecordPage();
    }

    public void userInfo(){
        loginset.NewRecordInfo(
                "ali",
                "yılmaz",
                "ali_yilmaz@hotmail.com",
                15,
                190000,
                "IT");

    }


}
