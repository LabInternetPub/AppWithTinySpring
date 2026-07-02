package cat.tecnocampus.application;

import cat.tecnocampus.tinySpring.core.annotation.Autowired;
import cat.tecnocampus.tinySpring.core.annotation.RestController;
import cat.tecnocampus.tinySpring.mvc.HttpRequest;
import cat.tecnocampus.tinySpring.mvc.HttpResponse;
import cat.tecnocampus.tinySpring.mvc.RequestMapping;

import java.util.Map;

@RestController
@RequestMapping("other")
public class MyOtherController {
    @Autowired
    private MyOtherServiceInterface myService;

    @RequestMapping("/second")
    public HttpResponse hello(HttpRequest  request) {
        Map<String, Object> responseBody = Map.of("message", "Bye bye, second!", "result", "no result");
        return new HttpResponse(200, responseBody);
    }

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

    public static String getStringAfterLastSlash(String input) {
        int lastIndex = input.lastIndexOf('/');
        if (lastIndex != -1 && lastIndex < input.length() - 1) {
            return input.substring(lastIndex + 1);
        }
        return "";
    }

}
