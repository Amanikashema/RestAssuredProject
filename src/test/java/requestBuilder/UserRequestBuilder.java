package requestBuilder;

import io.restassured.http.ContentType;
import io.restassured.mapper.ObjectMapperType;
import io.restassured.response.Response;
import payloadBuilder.UserPayload;

import static commons.Paths.BASE_URL;
import static io.restassured.RestAssured.given;

import static io.restassured.RestAssured.post;
import static io.restassured.path.json.JsonPath.given;

public class UserRequestBuilder {
    static String userToken;
    static String userID;

public static Response registerUser(String email, String password,String confirmPassword, String firstName, String lastName, String groupId){
    String apiPath = "register";


    Response response = given()
            .relaxedHTTPSValidation()
            .baseUri(BASE_URL)
            .basePath(apiPath)
            .accept(ContentType.JSON)
            .contentType(ContentType.JSON)
            .body(UserPayload.registerUserPayLoad(email, password,confirmPassword , firstName, lastName, groupId ))
            .post()
            .then().extract().response();

    userID = response.jsonPath().getString("data.id");
    return response;

}

public static Response userLogin(String email, String password){

    String path = "login";


    Response response =  given()
            .relaxedHTTPSValidation()
            .baseUri(BASE_URL)
            .basePath(path)
            .accept(ContentType.JSON)
            .contentType(ContentType.JSON)
            .body(UserPayload.userLoginPayload(email, password))
            .post()
            .then()
            .extract().response();

    userToken = response.jsonPath().getString("data.token");
//    System.out.println(userToken);
    return response;
}


}
