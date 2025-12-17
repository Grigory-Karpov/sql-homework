package page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class VerificationPage {
    private final SelenideElement codeField = $("[data-test-id=code] input");
    private final SelenideElement verifyButton = $("[data-test-id=action-verify]");

    // Конструктор: проверяем, что страница загрузилась (видим поле кода)
    public VerificationPage() {
        codeField.shouldBe(visible);
    }

    // Метод: вводим код
    // Возвращает DashboardPage, так как после успеха мы попадаем в личный кабинет
    public DashboardPage validVerify(String verificationCode) {
        codeField.setValue(verificationCode);
        verifyButton.click();
        return new DashboardPage();
    }
}