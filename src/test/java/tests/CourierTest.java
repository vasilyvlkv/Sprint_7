package tests;

import courier.CourierId;
import courier.LoginRequest;
import general.CredentialGenerator;
import general.ResponseMessage;
import io.qameta.allure.Description;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import courier.Courier;
import steps.CourierSteps;
import static org.apache.http.HttpStatus.*;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class CourierTest {
    private String login;
    private String password;
    private String name;
    private boolean created = false;
    private final CourierSteps steps = new CourierSteps();

    private final String messageLogin = "Этот логин уже используется. Попробуйте другой.";
    private final String messageNoBody = "Недостаточно данных для создания учетной записи";

    @Before
    @Description("уникальные логин, пароль, имя")
    public void setUp() {
        login = CredentialGenerator.getRandomString();
        password = CredentialGenerator.getRandomString();
        name = CredentialGenerator.getRandomString();
    }

    @Test
    @Description("курьера можно создать")
    public void testCreateCourier() {
        steps.getCourier(new Courier(login, password, name)).checkCreate();
        created = true;
    }

    @Test
    @Description("нельзя создать двух одинаковых курьеров")
    public void testNoCreateTwoCourier() {
        Courier courier = new Courier(login, password, name);
        if (steps.getCourierCode(courier) == SC_CREATED) {
            created = true;
            steps.getCourierCode(courier);
            steps.checkResponseMessage(new ResponseMessage(messageLogin), SC_CONFLICT);
        }
        assertTrue("Не удалось создать ни одного курьера", created);
    }

    @Test
    @Description("нельзя создать без body в запросе")
    public void testNoBodyCreate() {
        Integer statusCode = steps.getCourierCode();
        if (statusCode != SC_CREATED) {
            steps.checkResponseMessage(new ResponseMessage(messageNoBody), SC_BAD_REQUEST);
        } else {
            created = true;
        }
        assertFalse("Удалось создать курьера без body в запросе", created);
    }

    @Test
    @Description("нельзя создать со всеми обязательными полями null")
    public void testAllNullCreate() {
        Integer statusCode = steps.getCourierCode(new Courier());
        if (statusCode != SC_CREATED) {
            steps.checkResponseMessage(new ResponseMessage(messageNoBody), SC_BAD_REQUEST);
        } else {
            created = true;
        }
        assertFalse("Удалось создать курьера со всеми параметрами в запросе null", created);
    }

    @Test
    @Description("нельзя создать без логина")
    public void testFirstNullCreate() {
        Integer statusCode = steps.getCourierCode(new Courier(null, password, name));
        if (statusCode != SC_CREATED) {
            steps.checkResponseMessage(new ResponseMessage(messageNoBody), SC_BAD_REQUEST);
        } else {
            created = true;
        }
        assertFalse("Удалось создать курьера без логина", created);
    }

    @Test
    @Description("нельзя создать без пароля")
    public void testSecondNullCreate() {
        Integer statusCode = steps.getCourierCode(new Courier(login, null, name));
        if (statusCode != SC_CREATED) {
            steps.checkResponseMessage(new ResponseMessage(messageNoBody), SC_BAD_REQUEST);
        } else {
            created = true;
        }
        assertFalse("Удалось создать курьера без пароля", created);
    }

    @Test
    @Description("доп.задание: удаление курьера")
    public void testDelete() {
        steps.getCourier(new Courier(login, password, name)).checkCreate();
        //не используется tearDown(), тк в дальнейшем он может модифицироваться
        Integer id = steps.getLogin(new LoginRequest(login, password)).checkLogin();
        steps.deleteCourier(new CourierId(String.valueOf(id)), id).checkDelete();
    }

    @After
    @Description("удаление курьера")
    public void takeDown() {
        if (created) {
            Integer id = steps.getLogin(new LoginRequest(login, password)).checkLogin();
            steps.deleteCourier(new CourierId(String.valueOf(id)), id).checkDelete();
        }
    }
}
