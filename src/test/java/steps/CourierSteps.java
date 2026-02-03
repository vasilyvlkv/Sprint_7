package steps;

import courier.*;
import general.ResponseMessage;
import io.restassured.response.ValidatableResponse;

import static org.apache.http.HttpStatus.*;
import static org.junit.Assert.*;

public class CourierSteps {

    private final String errorMessageTemp = "ожидаемый ответ: ";
    private final CourierService api = new CourierService();
    private ValidatableResponse response;

    public CourierSteps getCourier(Courier courier) {
        response = api.createCourier(courier).then();
        return this;
    }

    public Integer getCourierCode() {
        response = api.createCourier().then();
        return response.extract().statusCode();
    }

    public Integer getCourierCode(Courier courier) {
        response = api.createCourier(courier).then();
        return response.extract().statusCode();
    }

    public void checkCreate() {
        response.assertThat().statusCode(SC_CREATED);
        CourierResponse courier = response.extract().body().as(CourierResponse.class);
        assertTrue("Ответ сервера должен содержать ok=true", courier.isOk());
        //return response.extract().statusCode();
    }

    public CourierSteps deleteCourier(CourierId courierId, Integer id) {
        response = api.deleteCourier(courierId, id).then();
        return this;
    }

    public void checkResponseMessage(ResponseMessage expectedError, int statusCode) {
        response.assertThat().statusCode(statusCode);
        ResponseMessage courier = response.extract().body().as(ResponseMessage.class);
        assertEquals(errorMessageTemp + expectedError.getMessage(), expectedError.getMessage(), courier.getMessage());
        //return response.extract().statusCode();
    }

    public void checkDelete() {
        response.assertThat().statusCode(SC_OK);
        CourierResponse courier = response.extract().body().as(CourierResponse.class);
        assertTrue("Ответ сервера должен содержать ok=true", courier.isOk());
        //return this;
    }

    public CourierSteps getLogin(LoginRequest login) {
        response = api.getLogin(login).then();
        return this;
    }

    public Integer checkLogin() {
        response.assertThat().statusCode(SC_OK);
        LoginResponse courierId = response.extract().body().as(LoginResponse.class);
        assertNotNull("Ответ сервера должен содержать id", courierId.getId());
        assertTrue("id курьера должен быть положительным числом", courierId.getId() > 0);
        return courierId.getId();
    }
}
