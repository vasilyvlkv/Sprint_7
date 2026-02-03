package tests;

import io.qameta.allure.Description;
import order.OrderRequest;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import java.util.Arrays;
import java.util.Collection;
import general.CredentialGenerator;

@RunWith(Parameterized.class)
public class OrderTest {

    private final OrderSteps steps = new OrderSteps();

    private final OrderRequest order;

    public OrderTest(OrderRequest order) {
        this.order = order;
    }

    @Parameterized.Parameters
    public static Collection<OrderRequest> data() {
        return Arrays.asList(
                new OrderRequest(
                        "Клара",
                        "Шуман",
                        "ул. Мелодийная, 15",
                        "1",
                        "+79991234567",
                        1,
                        CredentialGenerator.getRandomDate(),
                        "Хотела бы прокатиться в стильно-пижамном костюме!",
                        new String[]{"BLACK"}),
                new OrderRequest(
                        "Фанни",
                        "Мендельсон",
                        "пр-т Композиторский, 27",
                        "2",
                        "+79997654321",
                        2,
                        CredentialGenerator.getRandomDate(),
                        "Пожалуйста, проложите маршрут через волшебный лес!",
                        new String[]{"GREY"}),
                new OrderRequest(
                        "Лили",
                        "Буланже",
                        "ул. Лунной Симфонии, 42",
                        "2",
                        "+79997654321",
                        2,
                        CredentialGenerator.getRandomDate(),
                        "Не забудьте, что я планирую заехать на базу инопланетян!",
                        new String[]{"GREY", "BLACK"}),
                new OrderRequest(
                        "Эсмеральда",
                        "Омни",
                        "пер. Искусств, 9",
                        "3",
                        "+79990001122",
                        3,
                        CredentialGenerator.getRandomDate(),
                        "",
                        new String[]{})
        );
    }

    @Test
    @Description("создание заказов")
    public void orderCreate(){
        steps.createOrder(order).checkOrderResponse();
    }
}
