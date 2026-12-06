import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class invalidEmailShouldBlockSubmission {
        @Test
    void invalidEmailShouldBlockSubmission() {
        open("https://demoqa.com/automation-practice-form");
        $("#firstName").setValue("Juli");
        $("#lastName").setValue("Haneeva");
        $("#userEmail").setValue("invalid-email");
        $("[id=gender-radio-1]").click();
        $("#userNumber").setValue("9876728722");
        $("#submit").click();
    }
}
