package modules.Service31;
import modules.Service32.Service32Api;
import modules.Service34.Service34Api;
import modules.Service36.Service36Api;
import modules.Service37.Service37Api;
import modules.Service42.Service42Api;
import modules.Service48.Service48Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service31ClientFromService31")
public class Service31Client {
    @Autowired
    Service48Api service48Api;

    @Autowired
    Service42Api service42Api;

    @Autowired
    Service37Api service37Api;

    @Autowired
    Service36Api service36Api;

    @Autowired
    Service34Api service34Api;

    @Autowired
    Service32Api service32Api;

    public String getService32Names() {
        String input = service32Api.getService32Names();
        return input;
    }

    public String getService34Names() {
        String input = service34Api.getService34Names();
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

    public String getService42Names() {
        String input = service42Api.getService42Names();
        return input;
    }

    public String getService48Names() {
        String input = service48Api.getService48Names();
        return input;
    }
}