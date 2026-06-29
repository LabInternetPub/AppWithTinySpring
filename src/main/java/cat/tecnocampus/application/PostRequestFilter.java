package cat.tecnocampus.application;

import cat.tecnocampus.tinySpring.core.annotation.Component;
import cat.tecnocampus.tinySpring.mvc.Filter;
import cat.tecnocampus.tinySpring.mvc.FilterChain;
import cat.tecnocampus.tinySpring.mvc.HttpRequest;
import cat.tecnocampus.tinySpring.mvc.HttpResponse;

import java.util.Map;

@Component
public class PostRequestFilter implements Filter {
    @Override
    public boolean supports(HttpRequest request) {
        return "POST".equalsIgnoreCase(request.getMethod()); // only POST
    }

    @Override
    public HttpResponse doFilter(HttpRequest request, FilterChain chain) {
        if (request.getPath().contains("do not pass")) {
            Map<String, Object> responseBody = Map.of("message", "POST filter", "result", "Request blocked by PostRequestFilter");
            return new HttpResponse(403, responseBody);
        }
        HttpResponse response = chain.next(request); // delegate forward
        return response;
    }
}
