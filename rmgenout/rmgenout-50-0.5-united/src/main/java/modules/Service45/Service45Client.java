package modules.Service45;
import modules.Service39.Service39Api;
import modules.Service47.Service47Api;
import modules.Service48.Service48Api;
import modules.Service49.Service49Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service45ClientFromService45")
public class Service45Client {
    @Autowired
    Service49Api service49Api;

    @Autowired
    Service48Api service48Api;

    @Autowired
    Service47Api service47Api;

    @Autowired
    Service39Api service39Api;

    public String getService39Names() {
        String input = service39Api.getService39Names();
        return input;
    }

    public String getService47Names() {
        String input = service47Api.getService47Names();
        return input;
    }

    public String getService48Names() {
        String input = service48Api.getService48Names();
        return input;
    }

    public String getService49Names() {
        String input = service49Api.getService49Names();
        return input;
    }
}