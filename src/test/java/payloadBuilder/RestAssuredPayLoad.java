package payloadBuilder;

import com.github.javafaker.Bool;
import org.json.simple.JSONObject;

public class RestAssuredPayLoad {

    public static JSONObject createTestimonialsPayLoad(String title, String content, int rating, Boolean isPublic){
        JSONObject createTestimonials = new JSONObject();
        createTestimonials.put("title", title);
        createTestimonials.put("content", content);
        createTestimonials.put("rating", rating);
        createTestimonials.put("isPublic", isPublic);

        return createTestimonials;
    }

    public static JSONObject updateTestimonialsPayLoad(String title, String content, int rating){
        JSONObject updateTestimonials = new JSONObject();
        updateTestimonials.put("title", title);
        updateTestimonials.put("content", content);
        updateTestimonials.put("rating", rating);

        return updateTestimonials;
    }

}
