import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.empty;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class EmptyEmailTest {
    @Test
    void EmptyEmailTest() {
        open("https://demoqa.com/text-box");
        $("[id=userName]").setValue("Juli");

        $("[id=userEmail]").setValue("");

        $("[id=currentAddress]").setValue("г. Москва, ул. Тверская, д. 1").pressEnter();
        $("[id=permanentAddress]").setValue("г. Москва, ул. Тверская, д. 1").pressEnter();
        $("[id=submit]").click();

        $("[id=userEmail]").shouldBe(empty);


    }
}
