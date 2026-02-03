package tests;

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

    public Integer checkCreate() {
        response.assertThat().statusCode(SC_CREATED);
        CourierResponse createCourierResponseFromApi = response.extract().body().as(CourierResponse.class);
        assertTrue("Ответ сервера должен содержать ok=true", createCourierResponseFromApi.isOk());
        return response.extract().statusCode();
    }

    public CourierSteps deleteCourier(CourierId courierId, Integer id) {
        response = api.deleteCourierResponse(courierId, id).then();
        return this;
    }

    public Integer checkResponseMessage(ResponseMessage expectedError, int statusCode) {
        response.assertThat().statusCode(statusCode);
        ResponseMessage errorResponseFromApi = response.extract().body().as(ResponseMessage.class);
        assertEquals(errorMessageTemp + expectedError.getMessage(), expectedError.getMessage(), errorResponseFromApi.getMessage());
        return response.extract().statusCode();
    }

    public CourierSteps checkDelete() {
        response.assertThat().statusCode(SC_OK);
        CourierResponse deleteCourierFromApi = response.extract().body().as(CourierResponse.class);
        assertTrue("Ответ сервера должен содержать ok=true", deleteCourierFromApi.isOk());
        return this;
    }

    public CourierSteps getLogin(LoginRequest login) {
        response = api.getLoginCourierResponse(login).then();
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
