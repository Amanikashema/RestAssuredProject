package basicTests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.UUID;

@Test
public class UserRegistrationTests {

    String BaseURL = "https://ndosiautomation.co.za/APIDEV/";
    String registeredUserId;
    String adminToken;

    private String generateUniqueEmail() {
        return "group01_" + UUID.randomUUID().toString().replace("-", "") + "@Tests.test.com";
    }

    @Test(priority = 1)
    public void userRegistrationTest() {

        String registerUserPath = "/register";
        String dynamicEmail = generateUniqueEmail();

        String userRegistrationPayload = "{\n" +
                "  \"firstName\": \"Lebo\",\n" +
                "  \"lastName\": \"Testing\",\n" +
                "  \"email\": \"" + dynamicEmail + "\",\n" +
                "  \"password\": \"1234567!\",\n" +
                "  \"confirmPassword\": \"1234567!\",\n" +
                "  \"groupId\": \"c1ce77c4-bd1a-42ae-901f-fc3e534c55b8\"\n" +
                "}";

        Response response = RestAssured.given()
                .relaxedHTTPSValidation()
                .baseUri(BaseURL)
                .basePath(registerUserPath)
                .header("Content-Type", "application/json")
                .body(userRegistrationPayload)
                .log().all()
                .post()
                .then().extract().response();

        int responseStatusCode = response.getStatusCode();
        System.out.println("Status Code: " + responseStatusCode);
        System.out.println(("Response Body: " + response.getBody().asString()));
        Assert.assertEquals(responseStatusCode, 201, "Expected status code 201");

        registeredUserId = response.jsonPath().getString("data.id");
        Assert.assertNotNull(registeredUserId, "registeredUserId was not returned");
        // Code for user registration Tests.test
    }

    @Test(priority = 2)
    public void adminLoginTest() {

        String loginPath = "/login";
        String adminLoginPayload = "{\n" +
                "  \"email\": \"admin@gmail.com\",\n" +
                "  \"password\": \"@12345678\"\n" +
                "}";

        Response response = RestAssured.given()
                .relaxedHTTPSValidation()
                .baseUri(BaseURL)
                .basePath(loginPath)
                .header("Content-Type", "application/json")
                .body(adminLoginPayload)
                .log().all()
                .post()
                .then().extract().response();

        int responseStatusCode = response.getStatusCode();
        System.out.println("Status Code: " + responseStatusCode);
        System.out.println(("Response Body: " + response.getBody().asString()));
        Assert.assertEquals(responseStatusCode, 200, "Expected status code 200");

        adminToken = response.jsonPath().getString("data.token");
        Assert.assertNotNull(adminToken, "adminToken was not returned");
        // Code for admin login Tests.test
    }

    @Test(priority = 3, dependsOnMethods = {"userRegistrationTest", "adminLoginTest"})
    public void approveUser() {

        String approveUserPath = "/admin/users/" + registeredUserId + "/approve";

        Response response = RestAssured.given()
                .relaxedHTTPSValidation()
                .baseUri(BaseURL)
                .basePath(approveUserPath)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + adminToken)
                .log().all()
                .put()
                .then().extract().response();

        int responseStatusCode = response.getStatusCode();
        System.out.println("Status Code: " + responseStatusCode);
        System.out.println(("Response Body: " + response.getBody().asString()));
        Assert.assertEquals(responseStatusCode, 200, "Expected status code 200 when approving user");

    }

    @Test(priority = 4)
    public void changeUserRole() {
        String updateRolePath = "/admin/users/" + registeredUserId + "/role";
        String rolePayLoad = """
                {
                  "role": "admin"
                }""";

        Response response = RestAssured.given()
                .relaxedHTTPSValidation()
                .baseUri(BaseURL)
                .basePath(updateRolePath)
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + adminToken)
                .body(rolePayLoad)
                .log().all().put()
                .then().extract().response();

        int responseStatusCode = response.getStatusCode();
        System.out.println("Status Code: " + responseStatusCode);
        System.out.println(("Response Body: " + response.getBody().asString()));
        Assert.assertEquals(responseStatusCode, 200, "Expected status code 200 when user role updated");


    }
}


