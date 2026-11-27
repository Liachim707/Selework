package homework;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class DroppableTest {

    @BeforeAll
    static void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1280x800";
    }

    @Test
    void shouldDragElementIntoDroppableArea() {
        open("https://jqueryui.com/droppable/");

        // Переключаемся в iframe с демонстрацией.
        switchTo().frame($("iframe.demo-frame"));

        // Проверяем начальное состояние и запоминаем координаты элемента.
        $("#draggable").shouldBe(visible);
        $("#droppable")
                .shouldHave(text("Drop here"))
                .shouldNotHave(cssClass("ui-state-highlight"));

        Number initialLeft = executeJavaScript(
                "return document.querySelector('#draggable').getBoundingClientRect().left;"
        );
        Number initialTop = executeJavaScript(
                "return document.querySelector('#draggable').getBoundingClientRect().top;"
        );

        // Выполняем перетаскивание средствами браузерных Actions.
        actions()
                .dragAndDrop($("#draggable"), $("#droppable"))
                .perform();

        // Проверяем, что целевая область приняла элемент.
        $("#droppable")
                .shouldHave(cssClass("ui-state-highlight"))
                .shouldHave(text("Dropped!"));

        // Проверяем фактическое изменение положения перетаскиваемого элемента.
        Number finalLeft = executeJavaScript(
                "return document.querySelector('#draggable').getBoundingClientRect().left;"
        );
        Number finalTop = executeJavaScript(
                "return document.querySelector('#draggable').getBoundingClientRect().top;"
        );

        assertNotEquals(
                initialLeft.doubleValue(),
                finalLeft.doubleValue(),
                "Элемент должен изменить положение по горизонтали после перетаскивания"
        );
        assertNotEquals(
                initialTop.doubleValue(),
                finalTop.doubleValue(),
                "Элемент должен изменить положение по вертикали после перетаскивания"
        );
    }
}
