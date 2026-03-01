package modules.Service36;
import modules.Service35.Service35Api;
import modules.Service37.Service37Api;
import modules.Service38.Service38Api;
import modules.Service39.Service39Api;
import modules.Service40.Service40Api;
import modules.Service41.Service41Api;
import modules.Service47.Service47Api;
import modules.Service48.Service48Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service36ClientFromService36")
public class Service36Client {
    @Autowired
    Service48Api service48Api;

    @Autowired
    Service47Api service47Api;

    @Autowired
    Service41Api service41Api;

    @Autowired
    Service40Api service40Api;

    @Autowired
    Service39Api service39Api;

    @Autowired
    Service38Api service38Api;

    @Autowired
    Service37Api service37Api;

    @Autowired
    Service35Api service35Api;

    public String getService35Names() {
        String input = service35Api.getService35Names();
        return input;
    }

    public String getService37Names() {
        String input = service37Api.getService37Names();
        return input;
    }

    public String getService38Names() {
        String input = service38Api.getService38Names();
        return input;
    }

    public String getService39Names() {
        String input = service39Api.getService39Names();
        return input;
    }

    public String getService40Names() {
        String input = service40Api.getService40Names();
        return input;
    }

    public String getService41Names() {
        String input = service41Api.getService41Names();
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