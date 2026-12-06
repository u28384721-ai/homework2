import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class PracticeFormRequiredFieldsTest {
    @Test
    void SuccessfulFormSubmissionWithRequiredFieldsTest() {
        open("https://demoqa.com/automation-practice-form");
        $("[id=firstName]").setValue("Juli");
        $("[id=lastName]").setValue("Haneeva");

        $("[id=gender-radio-1]").click();
        $("[id=userNumber]").setValue("9876728722");

        $("[id=dateOfBirthInput]").click();
        $("[aria-label=\"Choose Thursday, December 24th, 2026\"]").click();
        $("[id=submit]").click();

        $("[id=example-modal-sizes-title-lg]").shouldHave(text("Thanks for submitting the form"));
        ;
    }
}
