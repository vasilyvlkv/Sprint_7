package courier;

import general.BaseService;
import io.qameta.allure.Step;
import io.restassured.response.Response;

public class CourierService extends BaseService {
    private final String postCreatePath = "/api/v1/courier";
    private final String postLoginPath = "/api/v1/courier/login";
    private final String deletePath = "/api/v1/courier/{id}";

    @Step("создание курьера")
    public Response createCourier(Courier courier) {
        return doPostRequest(postCreatePath, courier);
    }

    @Step("создание курьера без body")
    public Response createCourier() {
        return doPostRequest(postCreatePath);
    }

    @Step("авторизация курьера")
    public Response getLogin(LoginRequest login) {
        return doPostRequest(postLoginPath, login);
    }

    @Step("удаление курьера")
    public Response deleteCourier(CourierId courierId, Integer id) {
        return doDeleteRequest(deletePath, courierId, id);
    }
}
