package page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class DashboardPage {
    private final SelenideElement heading = $("[data-test-id=dashboard]");

    // Просто проверяем, что мы видим заголовок "Личный кабинет"
    public DashboardPage() {
        heading.shouldBe(visible);
    }
}