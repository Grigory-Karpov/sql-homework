import com.codeborne.selenide.Configuration;
import data.DataHelper;
import data.SQLHelper;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class LoginTest {

    @AfterAll
    static void teardown() {
        SQLHelper.cleanDatabase(); // Чистим БД после тестов
    }

    @Test
    void shouldLoginSuccessfully() {
        // 1. Открываем страницу
        Configuration.holdBrowserOpen = true; // Оставьте true, чтобы посмотреть глазами, потом уберите
        open("http://localhost:9999");

        // 2. Получаем данные пользователя
        var authInfo = DataHelper.getAuthInfo();

        // 3. Вводим логин и пароль
        $("[data-test-id=login] input").setValue(authInfo.getLogin());
        $("[data-test-id=password] input").setValue(authInfo.getPassword());
        $("[data-test-id=action-login]").click();

        // 4. Ждем появления поля для кода
        $("[data-test-id=code] input").shouldBe(visible);

        // 5. Идем в базу данных за кодом! (Самый важный момент)
        var verificationCode = SQLHelper.getVerificationCode();

        // 6. Вводим код
        $("[data-test-id=code] input").setValue(verificationCode);
        $("[data-test-id=action-verify]").click();

        // 7. Проверяем, что попали в личный кабинет (появился Dashboard)
        $("[data-test-id=dashboard]").shouldBe(visible);
    }
}