package tests;

import io.qameta.allure.Description;
import order.OrderRequest;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import java.util.Arrays;
import java.util.Collection;
import general.CredentialGenerator;
import steps.OrderSteps;

@RunWith(Parameterized.class)
public class OrderCreateTest {

    private final OrderSteps steps = new OrderSteps();

    private final OrderRequest order;

    public OrderCreateTest(OrderRequest order) {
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
                        "+70000000001",
                        1,
                        CredentialGenerator.getRandomDate(),
                        "Хотела бы прокатиться в стильно-пижамном костюме!",
                        new String[]{"GREY", "BLACK"}),
                new OrderRequest(
                        "Фанни",
                        "Мендельсон",
                        "пр-т Композиторский, 27",
                        "2",
                        "+70000000002",
                        2,
                        CredentialGenerator.getRandomDate(),
                        "Пожалуйста, проложите маршрут через волшебный лес!",
                        new String[]{"GREY"}),
                new OrderRequest(
                        "Лили",
                        "Буланже",
                        "ул. Лунной Симфонии, 42",
                        "3",
                        "+70000000003",
                        2,
                        CredentialGenerator.getRandomDate(),
                        "Не забудьте, что я планирую заехать на базу инопланетян!",
                        new String[]{"BLACK"}),
                new OrderRequest(
                        "Эсмеральда",
                        "Омни",
                        "пер. Искусств, 9",
                        "3",
                        "+70000000004",
                        4,
                        CredentialGenerator.getRandomDate(),
                        "",
                        new String[]{})
        );
    }

    @Test
    @Description("создание заказов")
    public void orderCreate(){
        steps.createOrder(order).checkOrder();
    }
}
