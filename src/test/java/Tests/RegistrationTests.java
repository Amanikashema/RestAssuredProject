package Tests;

import basicTests.UserRegistrationTests;
import com.github.javafaker.Faker;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import requestBuilder.AdminRequestBuilder;
import requestBuilder.UserRequestBuilder;

import java.sql.SQLException;

public class RegistrationTests {
    static String firstName;
    static String lastName;
    static String email;
    static String password;
    static String confirmPassword;
    static String groupId;
    static String adminEmail;
    static String adminPassword;

    static Faker faker = new Faker();

    @BeforeClass
    public static void setUpData() throws SQLException {
        firstName = faker.name().firstName();
        lastName = faker.name().lastName();
        email = "Group2" + faker.internet().emailAddress();
        password = "7654321!";
        confirmPassword = password;
        groupId = "c1ce77c4-bd1a-42ae-901f-fc3e534c55b8";
        adminEmail = "admin@gmail.com";
        adminPassword = "@12345678";
    }


    @Test(priority = 1)
    public void userRegistrationTest(){
        Response response = UserRequestBuilder.registerUser(firstName, lastName,email, password, confirmPassword , groupId);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 201);
        Assert.assertEquals(response.jsonPath().getString("message"), "Registration submitted successfully. Your account is pending admin approval.");
    }

    @Test(priority = 2)
    @Severity(SeverityLevel.CRITICAL)
    public void adminLoginTest(){
        Response response = AdminRequestBuilder.adminLogin();
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("message"), "Login successful");
    }

    @Test(priority = 3)
    public void approveUser(){
        Response response = AdminRequestBuilder.approveUser();
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("message"), "User approved successfully");
    }

    @Test(priority = 4)
    public void loginTest(){
        Response response = UserRequestBuilder.userLogin( email, password);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("message"), "Login successful");
    }



}

