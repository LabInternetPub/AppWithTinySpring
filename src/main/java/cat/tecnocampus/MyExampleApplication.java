
package cat.tecnocampus;

import cat.tecnocampus.tinySpring.TinySpringFramework;
import cat.tecnocampus.tinySpring.mvc.DispatcherServlet;
import cat.tecnocampus.tinySpring.mvc.HttpRequest;
import cat.tecnocampus.tinySpring.mvc.HttpResponse;

public class MyExampleApplication {
    public static void main(String[] args) {
        DispatcherServlet app = TinySpringFramework.run(MyExampleApplication.class, args);

        // With a real web server, these calls would be performed from a REST client
        System.out.println();
        HttpRequest request = new HttpRequest("GET", "first/hello/how are you");
        HttpResponse response = app.handleRequest(request);
        System.out.println(String.format("Response: status-> %s, body-> %s", response.getStatusCode(), response.getBody()));

        System.out.println();
        request = new HttpRequest("POST", "first/bye/TinySpring");
        response = app.handleRequest(request);
        System.out.println(String.format("Response: status-> %s, body-> %s", response.getStatusCode(), response.getBody()));

        System.out.println();
        request = new HttpRequest("GET", "first/hello/a");
        response = app.handleRequest(request);
        System.out.println(String.format("Response: status-> %s, body-> %s", response.getStatusCode(), response.getBody()));

        System.out.println();
        request = new HttpRequest("GET", "first/unexisting/path");
        response = app.handleRequest(request);
        System.out.println(String.format("Response: status-> %s, body-> %s", response.getStatusCode(), response.getBody()));

        System.out.println();
        request = new HttpRequest("GET", "second/second");
        response = app.handleRequest(request);
        System.out.println(String.format("Response: status-> %s, body-> %s", response.getStatusCode(), response.getBody()));

        System.out.println();
        request = new HttpRequest("GET", "second/hello/a");
        response = app.handleRequest(request);
        System.out.println(String.format("Response: status-> %s, body-> %s", response.getStatusCode(), response.getBody()));

        System.out.println();
        request = new HttpRequest("POST", "first/bye/do not pass");
        response = app.handleRequest(request);
        System.out.println(String.format("Response: status-> %s, body-> %s", response.getStatusCode(), response.getBody()));

        System.out.println();
        request = new HttpRequest("GET", "first/hello/admin/authorized");
        response = app.handleRequest(request);
        System.out.println(String.format("Response: status-> %s, body-> %s", response.getStatusCode(), response.getBody()));

        System.out.println();
        request = new HttpRequest("GET", "first/hello/admin/no no");
        response = app.handleRequest(request);
        System.out.println(String.format("Response: status-> %s, body-> %s", response.getStatusCode(), response.getBody()));
    }
}
