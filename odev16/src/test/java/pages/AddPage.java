package pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.commands.SelectOptionByTextOrIndex;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class AddPage {
    private SelenideElement addNewRecordButton = $("#addNewRecordButton");
    private SelenideElement firstNamebox = $(By.id("firstName"));
    private SelenideElement lastNameBox = $(By.id("lastName"));
    private SelenideElement eMailBox = $(By.id("userEmail"));
    private SelenideElement ageBox = $ (By.id("age"));
    private SelenideElement salaryBox = $(By.id("salary"));
    private SelenideElement departmentBox = $(By.id("department"));
    private SelenideElement submitButton = $(By.id("submit"));

    public void newRecordPage(){
        addNewRecordButton.click();

    }

    public void NewRecordInfo(String firstname,
                              String lastname ,
                              String email ,
                              int ageInfo ,
                              int salary,
                              String department ){
        firstNamebox.setValue(firstname);
        lastNameBox.setValue(lastname);
        eMailBox.setValue(email);
        ageBox.setValue(String.valueOf(ageInfo));
        salaryBox.setValue(String.valueOf(salary));;
        departmentBox.setValue(department);
        submitButton.click();





    }



}
