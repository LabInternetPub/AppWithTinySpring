package cat.tecnocampus.application;

import cat.tecnocampus.tinySpring.core.annotation.Component;
import cat.tecnocampus.tinySpring.validationAOP.Length;
import cat.tecnocampus.tinySpring.validationAOP.Validated;

@Component
@Validated
public class MyOtherService implements MyOtherServiceInterface {
    @Override
    public String doSomething(@Length(min = 5, max = 20) String param) {
        return param + " MOS";
    }
}
