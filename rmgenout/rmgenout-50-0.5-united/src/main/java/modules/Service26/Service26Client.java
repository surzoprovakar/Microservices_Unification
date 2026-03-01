package modules.Service26;
import modules.Service28.Service28Api;
import modules.Service31.Service31Api;
import modules.Service36.Service36Api;
import modules.Service37.Service37Api;
import modules.Service39.Service39Api;
import modules.Service45.Service45Api;
import modules.Service46.Service46Api;
import modules.Service48.Service48Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service26ClientFromService26")
public class Service26Client {
    @Autowired
    Service48Api service48Api;

    @Autowired
    Service46Api service46Api;

    @Autowired
    Service45Api service45Api;

    @Autowired
    Service39Api service39Api;

    @Autowired
    Service37Api service37Api;

    @Autowired
    Service36Api service36Api;

    @Autowired
    Service31Api service31Api;

    @Autowired
    Service28Api service28Api;

    public String getService28Names() {
        String input = service28Api.getService28Names();
        return input;
    }

    public String getService31Names() {
        String input = service31Api.getService31Names();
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

    public String getService45Names() {
        String input = service45Api.getService45Names();
        return input;
    }

    public String getService46Names() {
        String input = service46Api.getService46Names();
        return input;
    }

    public String getService48Names() {
        String input = service48Api.getService48Names();
        return input;
    }
}