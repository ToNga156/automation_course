// package utils;

// import java.io.IOException;
// import java.net.URI;
// import java.net.http.HttpClient;
// import java.net.http.HttpRequest;
// import java.net.http.HttpResponse;
// import java.util.HashMap;
// import java.util.Map;

// public class APIHelper {

//     private static final HttpClient client = HttpClient.newHttpClient();

//     public static HttpResponse<String> request(String method, String url, String body, Map<String, String> headers) throws IOException, InterruptedException {

//         HttpRequest.Builder builder = HttpRequest.newBuilder().uri(URI.create(url));

//         if (headers != null) {
//             headers.forEach(builder::header);
//         }

//         switch (method.toUpperCase()) {
//             case "GET":
//                 builder.GET();
//                 break;

//             case "POST":
//                 if (body != null) {
//                     builder.header("Content-Type", "application/json");
//                     builder.POST(HttpRequest.BodyPublishers.ofString(body));
//                 } else {
//                     builder.POST(HttpRequest.BodyPublishers.noBody());
//                 }
//                 break;

//             case "PUT":
//                 if (body != null) {
//                     builder.header("Content-Type", "application/json");
//                     builder.PUT(HttpRequest.BodyPublishers.ofString(body));
//                 }
//                 break;

//             case "DELETE":
//                 builder.DELETE();
//                 break;

//             default:
//                 throw new IllegalArgumentException("Unsupported method: " + method);
//         }

//         HttpRequest request = builder.build();

//         return client.send(request, HttpResponse.BodyHandlers.ofString());
//     }

//     public static HttpResponse<String> sendGet(String url)
//             throws IOException, InterruptedException {

//         return request("GET", url, null, null);
//     }

//     public static HttpResponse<String> sendPost(String url, String jsonBody)
//             throws IOException, InterruptedException {

//         return request("POST", url, jsonBody, null);
//     }

//     public static HttpResponse<String> sendPost(String url)
//             throws IOException, InterruptedException {

//         return request("POST", url, null, null);
//     }

//     public static String extractValue(String json, String key) {
//         String pattern = "\"" + key + "\":\"";
//         int start = json.indexOf(pattern);

//         if (start == -1) return null;

//         start += pattern.length();
//         int end = json.indexOf("\"", start);

//         return json.substring(start, end);
//     }

//     private static final String BASE_URL = "https://api.restful-api.dev";

//     public static void main(String[] args) {
//         // APIHelper apiHelper = new APIHelper();
//         // String url = "https://postman-echo.com/post";

//         // try {
//         //     HttpResponse<String> response = apiHelper.request("POST", url, "{ \"message\": \"This is expected to be sent back as part of response body.\" }", null);

//         //     System.out.println("Status Code: " + response.statusCode());
//         //     System.out.println("API Response: " + response.body());

//         // } catch (Exception e) {
//         //     System.err.println("[APIHelper] Error: " + e.getMessage());
//         // }

//         try {
//             String loginUrl = BASE_URL + "/auth/login";

//             String loginBody = "{ \"login\": \"ngaichi2004@gmail.com\", \"password\": \"@Ngaichi101215062004\" }";

//             HttpResponse<String> loginResponse = APIHelper.request("POST", loginUrl, loginBody, null);

//             System.out.println("Login Status: " + loginResponse.statusCode());
//             // System.out.println("Login Response: " + loginResponse.body());

//             String token = extractValue(loginResponse.body(), "token");

//             if (token == null) {
//                 System.out.println("Login failed - cannot get token");
//                 return;
//             }

//             System.out.println("Token: " + token);

//             String dashboardUrl = BASE_URL + "/dashboard-data";

//             Map<String, String> headers = new HashMap<>();
//             headers.put("Authorization", "Bearer " + token);

//             HttpResponse<String> dashboardResponse = APIHelper.request( "GET", dashboardUrl, null, headers);

//             // System.out.println("Dashboard Status: " + dashboardResponse.statusCode());
//             // System.out.println("Dashboard Response: " + dashboardResponse.body());

//             String apiKey = extractValue(dashboardResponse.body(), "apiKey");

//             if (apiKey != null) {
//                 System.out.println("API Key: " + apiKey);
//             } else {
//                 System.out.println("Cannot find apiKey");
//             }

//         } catch (Exception e) {
//             System.err.println("Error: " + e.getMessage());
//         }
//     }
// }