package Getting_Started_Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import io.github.cdimascio.dotenv.Dotenv;

import java.io.File;
import java.util.List;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class Getting_Started_Test {

    private static Dotenv dotenv;
    private static String bearer_token;
    private static String baseUriPost;

    @BeforeClass
    public static void setup(){
        dotenv = Dotenv.load();
        RestAssured.baseURI = dotenv.get("base_Uri");
        baseUriPost = dotenv.get("base_Uri_post");
        bearer_token = dotenv.get("bearer_token");
    }

    @Test
    public void simple_get_request() {

        int AppVersion = 4047;
        String AppVariant = "AUTO";
        int Soft_Update = 4047;
        String Soft_Update_Msg = "We've just released a new update! This version includes several improvements to enhance performance and stability. Update now to get the best experience.";
        Integer Hard_Update = null;
        String Hard_Update_Msg = null;
        Integer StageValue = null;
        String StageMessage = null;
        String ForceUpdateLink = "https://apps.apple.com/in/app/fieldassist-gt/id1586120346";
        Integer CohortId = null;
        boolean IsCohortConfig = false;

        given().
                header("Authorization", bearer_token)
                .when()
                .get("/config")
                .then().statusCode(200);

        given().
                header("Authorization", bearer_token)
                .when()
                .get("/config")
                .then().statusCode(200)
                .body(
                        "AppVersion", equalTo(AppVersion),
                        "AppVariant", equalTo(AppVariant),
                        "Soft_Update", equalTo(Soft_Update),
                        "Soft_Update_Msg", equalTo(Soft_Update_Msg),
                        "Hard_Update", equalTo(Hard_Update),
                        "Hard_Update_Msg", equalTo(Hard_Update_Msg),
                        "StageValue", equalTo(StageValue),
                        "StageMessage", equalTo(StageMessage),
                        "ForceUpdateLink", equalTo(ForceUpdateLink),
                        "CohortId", equalTo(CohortId),
                        "IsCohortConfig", equalTo(IsCohortConfig)
                );

    }

        @Test
        public void extract_response_data() {
            Response res = given()
                    .header("Authorization", bearer_token)
                    .when()
                    .get("/config")
                    .then()
                    .extract()
                    .response();

            System.out.println(res.asString());

            }

        @Test
        public void extract_single_value() {
            int AppVersion = given()
                    .header("Authorization", bearer_token)
                    .when()
                    .get("/config")
                    .then()
                    .statusCode(200)
                    .body("AppVersion", equalTo(4047))
                    .extract().path("AppVersion");

            System.out.println(AppVersion);
            System.out.println("testAPI");

    }

    @Test
    public void post_request() {

        File requestBody = new File("src/test/resources/postBody_Outlets.json");

        Response res = given()
                .baseUri(baseUriPost)
                .header("Authorization", bearer_token)
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/get-outlets-with-journey")
                .then()
                .statusCode(anyOf(is(200), is(201)))
                .extract()
                .response();

        int OutletId = res.jsonPath().getInt("[0][0].OutletId ");
        List<Integer> RouteIds = res.jsonPath().getList("[0][0].RouteIds ");

        System.out.println("OutletId: " + OutletId + " | RouteIds: " + RouteIds);
        System.out.println("Complete Json: " + res.asPrettyString());
    }
}
