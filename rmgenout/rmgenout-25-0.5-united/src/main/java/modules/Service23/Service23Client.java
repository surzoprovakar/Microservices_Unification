package modules.Service23;
import modules.Service17.Service17Api;
import modules.Service24.Service24Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service23ClientFromService23")
public class Service23Client {
    @Autowired
    Service24Api service24Api;

    @Autowired
    Service17Api service17Api;

    public String getService17Names() {
        String input = service17Api.getService17Names();
        return input;
    }

    public String getService24Names() {
        String input = service24Api.getService24Names();
        return input;
    }
}