package requestBuilder;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloadBuilder.RestAssuredPayLoad;
import static commons.Paths.BASE_URL;

import static io.restassured.RestAssured.given;
import static requestBuilder.AdminRequestBuilder.adminToken;

public class RestAssuredRequestBuilder {
    static String testimonialsId;

    public static Response createTestimonials(String title, String content, int rating, Boolean isPublic){
        String apiPath = "testimonials";

        Response response = given()
                .relaxedHTTPSValidation()
                .baseUri(BASE_URL)
                .basePath(apiPath)
                .header("Authorization", "Bearer " + adminToken)
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON)
                .body(RestAssuredPayLoad.createTestimonialsPayLoad(title, content, rating, isPublic))
                .post()
                .then()
                .extract().response();
        testimonialsId = response.jsonPath().getString("data.Id");
        return response;
    }

    public static Response updateTestimonials(String title, String content, int rating){
        String apiPath = "testimonials/" + testimonialsId;

        return given()
                .relaxedHTTPSValidation()
                .baseUri(BASE_URL)
                .basePath(apiPath)
                .header("Authorization", "Bearer " + adminToken)
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON)
                .body(RestAssuredPayLoad.updateTestimonialsPayLoad(title, content, rating))
                .put()
                .then()
                .extract().response();
    }


    public static Response deleteTestimonials(){
        String apiPath = "testimonials/" + testimonialsId;

        return given()
                .relaxedHTTPSValidation()
                .baseUri(BASE_URL)
                .basePath(apiPath)
                .header("Authorization", "Bearer " + adminToken)
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON)
                .delete()
                .then()
                .extract().response();

    }

    public static Response getCourses(String category, String level) {
        String apiPath = "courses";

        return given()
                .relaxedHTTPSValidation()
                .baseUri(BASE_URL)
                .basePath(apiPath)
                .accept(ContentType.JSON)
                .queryParam("category", category)
                .queryParam("level", level)
                .get()
                .then()
                .extract().response();
    }

}
