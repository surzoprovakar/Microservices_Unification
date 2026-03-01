package modules.Service42;
import modules.Service38.Service38Api;
import modules.Service43.Service43Api;
import modules.Service44.Service44Api;
import modules.Service45.Service45Api;
import modules.Service46.Service46Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service42ClientFromService42")
public class Service42Client {
    @Autowired
    Service46Api service46Api;

    @Autowired
    Service45Api service45Api;

    @Autowired
    Service44Api service44Api;

    @Autowired
    Service43Api service43Api;

    @Autowired
    Service38Api service38Api;

    public String getService38Names() {
        String input = service38Api.getService38Names();
        return input;
    }

    public String getService43Names() {
        String input = service43Api.getService43Names();
        return input;
    }

    public String getService44Names() {
        String input = service44Api.getService44Names();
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
}