import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;


public class SimplePracticeFormTest extends TestBase {

    @Test
    void successfulRequiredFormTest() {
        open(BASE_URL + "text-box");
        $("#userName").setValue("Andrey Starush");
        $("#userEmail").setValue("test@test.com");
        $("#submit").click();

        $("#name").shouldHave(text("Andrey Starush"));
        $("#email").shouldHave(text("test@test.com"));
    }

    @Test
    void emptyFormTest() {
        open(BASE_URL + "text-box");
        $("#submit").click();

        $("#output #name").shouldNot(exist);
        $("#output #email").shouldNot(exist);
        $("#output #currentAddress").shouldNot(exist);
        $("#output #permanentAddress").shouldNot(exist);
    }
}