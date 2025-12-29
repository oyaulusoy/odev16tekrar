package pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;

public class AddPage {

    public SelenideElement addButton = $("#addNewRecordButton");
    public SelenideElement firstName = $("#firstName");
    public SelenideElement lastName = $("#lastName");
    public SelenideElement email = $("#userEmail");
    public SelenideElement age = $("#age");
    public SelenideElement salary = $("#salary");
    public SelenideElement department = $("#department");
    public SelenideElement submitBtn = $("#submit");

    // tablo gövdesi
    public SelenideElement tableBody = $("div.rt-tbody");

    public SelenideElement editButton = $("span[title='Edit']");

    public void newRecordPage(){
        addButton.click();
    }

    public void NewRecordInfo(String name,String surname,String mail,int userAge,int userSalary,String dept){
        firstName.setValue(name);
        lastName.setValue(surname);
        email.setValue(mail);
        age.setValue(String.valueOf(userAge));
        salary.setValue(String.valueOf(userSalary));
        department.setValue(dept);
        submitBtn.click();
    }

    public void editRecord(String newName){
        editButton.click();
        firstName.clear();
        firstName.setValue(newName);
        submitBtn.click();
    }

    public String getTableText(){
        return tableBody.getText();
    }
}
