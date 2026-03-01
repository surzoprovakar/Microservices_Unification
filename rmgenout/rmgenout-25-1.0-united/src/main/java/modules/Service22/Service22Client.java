package modules.Service22;
import modules.Service23.Service23Api;
import modules.Service24.Service24Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service22ClientFromService22")
public class Service22Client {
    @Autowired
    Service24Api service24Api;

    @Autowired
    Service23Api service23Api;

    public String getService23Names() {
        String input = service23Api.getService23Names();
        return input;
    }

    public String getService24Names() {
        String input = service24Api.getService24Names();
        return input;
    }
}