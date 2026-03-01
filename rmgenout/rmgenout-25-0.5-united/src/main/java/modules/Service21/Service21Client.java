package modules.Service21;
import modules.Service24.Service24Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service21ClientFromService21")
public class Service21Client {
    @Autowired
    Service24Api service24Api;

    public String getService24Names() {
        String input = service24Api.getService24Names();
        return input;
    }
}