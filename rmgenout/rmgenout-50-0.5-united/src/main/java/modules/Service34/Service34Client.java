package modules.Service34;
import modules.Service28.Service28Api;
import modules.Service36.Service36Api;
import modules.Service37.Service37Api;
import modules.Service39.Service39Api;
import modules.Service47.Service47Api;
import modules.Service48.Service48Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service34ClientFromService34")
public class Service34Client {
    @Autowired
    Service48Api service48Api;

    @Autowired
    Service47Api service47Api;

    @Autowired
    Service39Api service39Api;

    @Autowired
    Service37Api service37Api;

    @Autowired
    Service36Api service36Api;

    @Autowired
    Service28Api service28Api;

    public String getService28Names() {
        String input = service28Api.getService28Names();
        return input;
    }

    public String getService36Names() {
        String input = service36Api.getService36Names();
        return input;
    }

    public String getService37Names() {
        String input = service37Api.getService37Names();
        return input;
    }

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
}