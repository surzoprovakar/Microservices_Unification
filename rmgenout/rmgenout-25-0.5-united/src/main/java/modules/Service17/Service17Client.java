package modules.Service17;
import modules.Service21.Service21Api;
import modules.Service24.Service24Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service17ClientFromService17")
public class Service17Client {
    @Autowired
    Service24Api service24Api;

    @Autowired
    Service21Api service21Api;

    public String getService21Names() {
        String input = service21Api.getService21Names();
        return input;
    }

    public String getService24Names() {
        String input = service24Api.getService24Names();
        return input;
    }
}