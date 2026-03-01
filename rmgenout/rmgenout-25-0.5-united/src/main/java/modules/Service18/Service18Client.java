package modules.Service18;
import modules.Service20.Service20Api;
import modules.Service24.Service24Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service18ClientFromService18")
public class Service18Client {
    @Autowired
    Service24Api service24Api;

    @Autowired
    Service20Api service20Api;

    public String getService20Names() {
        String input = service20Api.getService20Names();
        return input;
    }

    public String getService24Names() {
        String input = service24Api.getService24Names();
        return input;
    }
}