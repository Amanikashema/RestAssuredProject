package requestBuilder;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloadBuilder.UserPayload;

import static commons.Paths.BASE_URL;
import static io.restassured.RestAssured.given;

public class AdminRequestBuilder {

    static String adminToken;

public static Response approveUser(){
    String apiPath = "admin/users/" + UserRequestBuilder.userID + "/approve";

    return given()
            .relaxedHTTPSValidation()
            .baseUri(BASE_URL)
            .basePath(apiPath)
            .accept(ContentType.JSON)
            .header("Authorization", "Bearer " + adminToken)
            .put()
            .then()
            .extract().response();

}


public static Response adminLogin(){
    String path = "login";

    Response response = given()
            .baseUri(BASE_URL)
            .basePath(path)
            .relaxedHTTPSValidation()
            .accept(ContentType.JSON)
            .contentType(ContentType.JSON)
            .body(UserPayload.userLoginPayload("admin@gmail.com", "@12345678"))
            .post().then()
            .extract().response();

    adminToken = response.jsonPath().getString("data.token");
return response;
    }

}

