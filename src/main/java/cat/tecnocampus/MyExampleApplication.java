
package cat.tecnocampus;

import cat.tecnocampus.tinySpring.TinySpringFramework;
import cat.tecnocampus.tinySpring.mvc.DispatcherServlet;
import cat.tecnocampus.tinySpring.mvc.HttpRequest;
import cat.tecnocampus.tinySpring.mvc.HttpResponse;

public class MyExampleApplication {
    public static void main(String[] args) {
        DispatcherServlet app = TinySpringFramework.run(MyExampleApplication.class, args);

        // With a real web server, these calls would be performed from a REST client

        // call GET first/hello correct parameters
        System.out.println();
        HttpRequest request = new HttpRequest("GET", "first/hello/how are you");
        HttpResponse response = app.handleRequest(request);
        System.out.println(String.format("Response: status-> %s, body-> %s", response.getStatusCode(), response.getBody()));

        // call POST first/bye
        System.out.println();
        request = new HttpRequest("POST", "first/bye/TinySpring");
        response = app.handleRequest(request);
        System.out.println(String.format("Response: status-> %s, body-> %s", response.getStatusCode(), response.getBody()));

        // call GET first/hello incorrect parameters
        System.out.println();
        request = new HttpRequest("GET", "first/hello/a");
        response = app.handleRequest(request);
        System.out.println(String.format("Response: status-> %s, body-> %s", response.getStatusCode(), response.getBody()));

        // call GET unexisting path
        System.out.println();
        request = new HttpRequest("GET", "first/unexisting/path");
        response = app.handleRequest(request);
        System.out.println(String.format("Response: status-> %s, body-> %s", response.getStatusCode(), response.getBody()));

        // call a sencond restController correct parameters
        System.out.println();
        request = new HttpRequest("GET", "other/hello/how are you");
        response = app.handleRequest(request);
        System.out.println(String.format("Response: status-> %s, body-> %s", response.getStatusCode(), response.getBody()));

        // call a sencond restController incorrect parameters
        System.out.println();
        request = new HttpRequest("GET", "other/hello/a");
        response = app.handleRequest(request);
        System.out.println(String.format("Response: status-> %s, body-> %s", response.getStatusCode(), response.getBody()));

        // a PostFilter bocks the call "do not pass". The filter lives in the application
        System.out.println();
        request = new HttpRequest("POST", "first/bye/do not pass");
        response = app.handleRequest(request);
        System.out.println(String.format("Response: status-> %s, body-> %s", response.getStatusCode(), response.getBody()));

        // calls an authorized path. The security filter authorizes. The filter lives in the TinySpring within the mvc
        System.out.println();
        request = new HttpRequest("GET", "first/hello/admin/authorized");
        response = app.handleRequest(request);
        System.out.println(String.format("Response: status-> %s, body-> %s", response.getStatusCode(), response.getBody()));

        // calls an unauthorized path. The security filter does not authorize. The filter lives in the TinySpring within the mvc
        System.out.println();
        request = new HttpRequest("GET", "first/hello/admin/no no");
        response = app.handleRequest(request);
        System.out.println(String.format("Response: status-> %s, body-> %s", response.getStatusCode(), response.getBody()));
    }
}
