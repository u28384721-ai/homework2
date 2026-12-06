import org.junit.jupiter.api.Test;
import static com.codeborne.selenide.Condition.empty;

import static com.codeborne.selenide.Selenide.*;

public class RegistrationWithoutMobileTest {
    @Test
    void RegistrationWithoutMobileTest() {
        open("https://demoqa.com/automation-practice-form");
        $("[id=firstName]").setValue("Juli");
        $("[id=lastName]").setValue("Haneeva");
        $("[id=userEmail]").setValue("julihaneeva@mail.ru");
        $("[id=gender-radio-1]").click();
        $("[id=userNumber]").setValue("");
        $("[id=submit]").click();
        $("[id=userNumber]").shouldBe(empty);


    }

}
