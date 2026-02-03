package tests;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.Test;
import java.util.List;

public class OrderResponseTest {
    private final OrderSteps steps = new OrderSteps();
    List<String> station = List.of("1", "2");
    Integer limit = 5;
    Integer page = 0;

    @Test
    public void orderListWithoutCourierIdTest() throws JsonProcessingException {
        steps.listOrderResponse(null, station, limit, page).checkOrderListResponse(limit);
    }

    @Test
    public void allOrderListTest() throws JsonProcessingException {
        steps.listOrderResponse(null, null, null, null).checkOrderListResponse();
    }

    @Test
    public void orderListWithoutNearestStationTest() throws JsonProcessingException {
        steps.listOrderResponse(null, null, null, page).checkOrderListResponse(30);
    }
}
