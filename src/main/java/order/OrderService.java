package order;

import com.fasterxml.jackson.core.JsonProcessingException;
import general.BaseService;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import java.util.List;

public class OrderService extends BaseService {
    private final String postCreatePath = "/api/v1/orders";
    private final String getListPath = "/api/v1/orders";

    @Step("создание заказа")
    public Response createOrder(OrderRequest orders) {
        return doPostRequest(postCreatePath, orders);
    }

    @Step("получение списка заказов")
    public Response listOrder(Integer courierId, List<String> nearestStation, Integer limit, Integer page) throws JsonProcessingException {
        return doGetRequest(getListPath, courierId, nearestStation, limit, page);
    }
}
