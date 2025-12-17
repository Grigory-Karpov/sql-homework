import data.DataHelper;
import data.SQLHelper;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import page.LoginPage;

import static com.codeborne.selenide.Selenide.open;

public class LoginTest {

    @AfterAll
    static void teardown() {
        SQLHelper.cleanDatabase();
    }

    @Test
    void shouldLoginSuccessfully() {
        // 1. Открываем страницу (сразу инициализируем LoginPage)
        var loginPage = open("http://localhost:9999", LoginPage.class);

        // 2. Получаем данные пользователя
        var authInfo = DataHelper.getAuthInfo();

        // 3. Выполняем вход (метод возвращает страницу верификации)
        var verificationPage = loginPage.validLogin(authInfo);

        // 4. Получаем код из базы
        var verificationCode = SQLHelper.getVerificationCode();

        // 5. Вводим код и проверяем, что попали в кабинет (DashboardPage загрузится сам)
        verificationPage.validVerify(verificationCode);
    }
}