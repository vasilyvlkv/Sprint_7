package tests;

import com.fasterxml.jackson.core.JsonProcessingException;
import io.qameta.allure.Description;
import org.junit.Test;
import steps.OrderSteps;

import java.util.List;

public class OrderListTest {
    private final OrderSteps steps = new OrderSteps();
    List<String> station = List.of("1", "2");
    Integer paging = 30;
    Integer limit = 5;
    Integer page = 0;

    @Test
    @Description("запрос заказов без указания id курьера")
    public void orderListTest() throws JsonProcessingException {
        steps.listOrder(null, station, limit, page).checkOrderList(limit);
    }

    @Test
    @Description("запрос всех заказов")
    public void allOrderListTest() throws JsonProcessingException {
        steps.listOrder(null, null, null, null).checkOrderList();
    }

    @Test
    @Description("запрос страницы заказов")
    public void pageOrderListTest() throws JsonProcessingException {
        steps.listOrder(null, null, null, page).checkOrderList(paging);
    }
}
