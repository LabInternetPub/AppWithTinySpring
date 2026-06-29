package cat.tecnocampus.application;

import cat.tecnocampus.tinySpring.core.annotation.Autowired;
import cat.tecnocampus.tinySpring.core.annotation.RestController;
import cat.tecnocampus.tinySpring.mvc.HttpMethod;
import cat.tecnocampus.tinySpring.mvc.HttpRequest;
import cat.tecnocampus.tinySpring.mvc.HttpResponse;
import cat.tecnocampus.tinySpring.mvc.RequestMapping;

import java.util.Map;

@RestController
@RequestMapping("first")
public class MyController {
    @Autowired
    private MyService myService;

    @RequestMapping(value = "/hello")
    public HttpResponse handleHelloRequest(HttpRequest request) {
        System.out.println("MyController -- Handling request for path: " + request.getPath());
        String param = getStringAfterLastSlash(request.getPath());
        String result;
        try {
            result = myService.doSomething(param);
        }
        catch (Exception e) {
            Map<String, Object> responseBody = Map.of("message", param, "result", e.getMessage());
            return new HttpResponse(400, responseBody);
        }

        Map<String, Object> responseBody = Map.of("message", "Hello, World!", "result", result);
        return new HttpResponse(200, responseBody);
    }

    @RequestMapping(value = "/bye", method = HttpMethod.POST)
    public HttpResponse handleByeRequest(HttpRequest request) {
        System.out.println("MyController -- Handling request for path: " + request.getPath());
        String param = getStringAfterLastSlash(request.getPath());
        String result = myService.doSomething(param);

        Map<String, Object> responseBody = Map.of("message", "Bye bye, people!", "result", result);
        return new HttpResponse(200, responseBody);
    }

    public static String getStringAfterLastSlash(String input) {
        int lastIndex = input.lastIndexOf('/');
        if (lastIndex != -1 && lastIndex < input.length() - 1) {
            return input.substring(lastIndex + 1);
        }
        return "";
    }
}
