package Tests;

import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import requestBuilder.RestAssuredRequestBuilder;

import java.sql.SQLException;

public class RestAssuredTests {

    static String title;
    static String content;
    static int  rating;
    static boolean isPublic;
    static Faker faker = new Faker();

    @BeforeClass
    public static void setUpData() throws SQLException {
        title = faker.book().title();
        content = faker.lorem().sentence();
        rating = 5;
        isPublic = true;

    }

    @Test(priority = 1)
    public void createTestimonialsTest(){
        Response response = RestAssuredRequestBuilder.createTestimonials(title, content, rating, isPublic);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 201);
    }

    @Test(priority = 2)
    public void updateTestimonialsTest(){
        Response response = RestAssuredRequestBuilder.updateTestimonials(title, content, rating);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test(priority = 3)
    public void deleteTestimonialsTest(){
        Response response = RestAssuredRequestBuilder.deleteTestimonials();
        response.then().log().all();
        Assert.assertTrue(true);
        Assert.assertEquals(response.jsonPath().getString("message"), "Testimonial deleted successfully");
        Assert.assertEquals(response.getStatusCode(), 200);
    }


    @Test(priority = 4)
    public void getCoursesTest() {
        Response response = RestAssuredRequestBuilder.getCourses("automation", "beginner");
        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);
    }

}
