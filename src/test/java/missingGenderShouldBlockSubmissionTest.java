import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.empty;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class missingGenderShouldBlockSubmissionTest {
    @Test
    void invalidEmailShouldBlockSubmission() {
        open("https://demoqa.com/automation-practice-form");
        $("[id=firstName]").setValue("Juli");
        $("[id=lastName]").setValue("Haneeva");
        $("[id=userEmail]").setValue("julihaneeva@mail.ru");

        $("[id=userNumber]").setValue("9876728722");
        $("[id=submit]").click();
        $("[id=gender-radio-1]").shouldNotBe(empty);
        $("[id=gender-radio-2]").shouldNotBe(empty);
        $("[id=gender-radio-3]").shouldNotBe(empty);
    }
}

