package tests;

import courier.Courier;
import courier.CourierId;
import courier.LoginRequest;
import general.CredentialGenerator;
import general.ResponseMessage;
import io.qameta.allure.Description;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import steps.CourierSteps;
import static org.junit.Assert.assertEquals;
import static org.apache.http.HttpStatus.SC_BAD_REQUEST;
import static org.apache.http.HttpStatus.SC_NOT_FOUND;

public class LoginTest {
    private String login;
    private String password;
    private String name;
    private Integer id;
    private final CourierSteps steps = new CourierSteps();

    private final String messageNotLogin = "Недостаточно данных для входа";
    private final String messageNoCreds = "Учетная запись не найдена";

    @Before
    @Description("создание курьера")
    public void setUp() {
        login = CredentialGenerator.getRandomString();
        password = CredentialGenerator.getRandomString();
        name = CredentialGenerator.getRandomString();

        steps.getCourier(new Courier(login, password, name)).checkCreate();
        id = steps.getLogin(new LoginRequest(login, password)).checkLogin();
    }

    @Test
    @Description("можно залогиниться")
    public void testLogin() {
        assertEquals("корректный id не получен", id, steps.getLogin(new LoginRequest(login, password)).checkLogin());
    }

    @Test
    @Description("нельзя залогиниться без логина")
    public void testNoLogin() {
        steps.getLogin(new LoginRequest(null, password)).checkResponseMessage(new ResponseMessage(messageNotLogin), SC_BAD_REQUEST);
    }

    @Test
    @Description("нельзя залогиниться без пароля")
    public void testNoPassword() {
        steps.getLogin(new LoginRequest(login, "")).checkResponseMessage(new ResponseMessage(messageNotLogin), SC_BAD_REQUEST);
    }

    @Test
    @Description("нельзя залогиниться без пароля")
    public void testWrongCreds() {
        steps.getLogin(new LoginRequest(login, password.substring(1))).checkResponseMessage(new ResponseMessage(messageNoCreds), SC_NOT_FOUND);
    }

    @After
    @Description("удаление курьера")
    public void takeDown() {
        steps.deleteCourier(new CourierId(String.valueOf(id)), id).checkDelete();
    }

}
