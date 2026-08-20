package steps;

import com.fasterxml.jackson.core.JsonProcessingException;
import io.restassured.response.ValidatableResponse;
import order.OrderRequest;
import order.OrderResponse;
import order.OrderService;
import order.OrderTrack;
import java.util.List;
import static org.apache.http.HttpStatus.SC_CREATED;
import static org.apache.http.HttpStatus.SC_OK;
import static org.junit.Assert.*;
import static org.junit.Assert.assertNotNull;

public class OrderSteps {
    private final OrderService orderApi = new OrderService();
    private ValidatableResponse response;

    public OrderSteps createOrder(OrderRequest order){
        response = orderApi.createOrder(order).then();
        return this;
    }

    public OrderSteps listOrder(Integer courierId, List<String> nearestStation, Integer limit, Integer page) throws JsonProcessingException {
        response = orderApi.listOrder(courierId, nearestStation, limit, page).then();
        return this;
    }

    public void checkOrder() {
        response.assertThat().statusCode(SC_CREATED);
        OrderTrack order = response.extract().body().as(OrderTrack.class);
        assertNotNull("не получен id", order.getTrack());
        assertTrue("некорректный id", order.getTrack() > 0);
    }

    public void checkOrderList(int expectedCount) {
        response.assertThat().statusCode(SC_OK);
        OrderResponse order = response.extract().body().as(OrderResponse.class);
        assertNotNull("не получен orders", order.getOrders());
        assertNotNull("не получен pageInfo", order.getPageInfo());
        assertNotNull("не получен availableStations", order.getAvailableStations());
        int actualCount = order.getOrders().size();
        assertEquals(
                String.format("должно быть: %d, получили: %d", expectedCount, actualCount),
                expectedCount,
                actualCount
        );
    }

    public void checkOrderList() {
        response.assertThat().statusCode(SC_OK);
        OrderResponse order = response.extract().body().as(OrderResponse.class);
        assertNotNull("не получен orders", order.getOrders());
        assertNotNull("не получен pageInfo", order.getPageInfo());
        assertNotNull("не получен availableStations", order.getAvailableStations());
    }
}
