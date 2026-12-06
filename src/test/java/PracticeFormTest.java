import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class PracticeFormTest {
    @Test
    void TextBoxMinimalSuccessTest() {
        open("https://demoqa.com/text-box");
        $("[id=userName]").setValue("Juli");

        $("[id=userEmail]").setValue("juliyaj@mail.ru");

        $("[id=currentAddress]").setValue("г. Москва, ул. Тверская, д. 1").pressEnter();
        $("[id=permanentAddress]").setValue("г. Москва, ул. Тверская, д. 1").pressEnter();
        $("[id=submit]").click();

        $("[id=name]").shouldHave(text("Juli"));
        $("[id=email]").shouldHave(text("juliyaj@mail.ru"));
        $("[id=currentAddress]").shouldHave(value("г. Москва, ул. Тверская, д. 1"));
        $("[id=permanentAddress]").shouldHave(value("г. Москва, ул. Тверская, д. 1"));


    }
}

