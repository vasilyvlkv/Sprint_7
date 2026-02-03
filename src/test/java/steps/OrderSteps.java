package tests;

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
    private OrderService orderApi = new OrderService();
    private ValidatableResponse response;

    public OrderSteps createOrder(OrderRequest order){
        response = orderApi.createOrder(order).then();
        return this;
    }

    public OrderSteps listOrderResponse(Integer courierId, List<String> nearestStation, Integer limit, Integer page) throws JsonProcessingException {
        response = orderApi.listOrderResponse(courierId, nearestStation, limit, page).then();
        return this;
    }

    public OrderSteps checkOrderResponse() {
        response.assertThat().statusCode(SC_CREATED);
        OrderTrack ordersCreateResponseFromApi = response.extract().body().as(OrderTrack.class);
        assertNotNull("Ответ сервера должен содержать id", ordersCreateResponseFromApi.getTrack());
        assertTrue("id курьера должен быть положительным числом", ordersCreateResponseFromApi.getTrack() > 0);
        return this;
    }

    public OrderSteps checkOrderListResponse(int expectedOrdersCount) {
        response.assertThat().statusCode(SC_OK);
        OrderResponse orderListResponseFromApi = response.extract().body().as(OrderResponse.class);
        assertNotNull("Массив 'orders' не должен быть пустым", orderListResponseFromApi.getOrders());
        assertNotNull("Объект 'pageInfo' не должен быть пустым", orderListResponseFromApi.getPageInfo());
        assertNotNull("Массив 'availableStations' не должен быть пустым", orderListResponseFromApi.getAvailableStations());
        int actualOrdersCount = orderListResponseFromApi.getOrders().size();
        assertEquals(
                String.format("Ожидаемое количество заказов: %d, фактическое: %d", expectedOrdersCount, actualOrdersCount),
                expectedOrdersCount,
                actualOrdersCount
        );
        return this;
    }

    public OrderSteps checkOrderListResponse() {
        response.assertThat().statusCode(SC_OK);
        OrderResponse orderListResponseFromApi = response.extract().body().as(OrderResponse.class);
        assertNotNull("Массив 'orders' не должен быть пустым", orderListResponseFromApi.getOrders());
        assertNotNull("Объект 'pageInfo' не должен быть пустым", orderListResponseFromApi.getPageInfo());
        assertNotNull("Массив 'availableStations' не должен быть пустым", orderListResponseFromApi.getAvailableStations());

        return this;
    }
}
