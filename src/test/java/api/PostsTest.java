package api;                                          // matches the folder name "api"
import static io.restassured.RestAssured.*;           // gives you given()
import static org.hamcrest.Matchers.*;                // gives you equalTo()
import org.testng.annotations.Test;                   // same @Test as your UI tests

public class PostsTest {
    @Test
    public void getPost() {
        given().baseUri("https://jsonplaceholder.typicode.com")  // which server
                .when().get("/posts/1")                                  // send a GET request
                .then().statusCode(200)                                  // expect 200 OK
                .body("id", equalTo(1));                          // JSON field "id" should be 1
    }

    @Test
    public void createPost() {
        String json = "{\"title\":\"hi\",\"body\":\"x\",\"userId\":1}"; // the data to send
        given().baseUri("https://jsonplaceholder.typicode.com")        // which server
                .contentType("application/json")                         // "I'm sending JSON"
                .body(json)                                              // attach the data
                .when().post("/posts")                                          // send a POST request
                .then().statusCode(201)                                         // 201 = Created
                .body("title", equalTo("hi"));                           // the server echoes our title back
    }

    @Test
    public void getMissingPost() {
        given().baseUri("https://jsonplaceholder.typicode.com")  // which server
                .when().get("/posts/99999")                              // a post that doesn't exist
                .then().statusCode(404);                                 // expect "Not Found"
    }

    @Test
    public void extractId() {
        int id = given().baseUri("https://jsonplaceholder.typicode.com") // which server
                .when().get("/posts/1")                                 // call the API
                .then().statusCode(200)                                 // check the status first
                .extract().path("id");                                  // pull "id" out of the JSON
        System.out.println("Got id " + id);                              // now it's a normal Java variable
    }
}