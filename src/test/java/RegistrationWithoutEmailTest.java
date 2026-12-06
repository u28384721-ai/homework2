import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.empty;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class RegistrationWithoutEmailTest {
    @Test
    void RegistrationWithoutEmailTest() {
        open("https://demoqa.com/automation-practice-form");
        $("[id=firstName]").setValue("Juli");
        $("[id=lastName]").setValue("Haneeva");
        $("[id=userEmail]").setValue("");
        $("[id=gender-radio-1]").click();
        $("[id=userNumber]").setValue("9876728722");
        $("[id=submit]").click();
        $("[id=userNumber]").shouldBe(empty);
    }
}

