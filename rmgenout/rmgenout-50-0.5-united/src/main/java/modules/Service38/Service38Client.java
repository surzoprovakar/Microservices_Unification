package modules.Service38;
import modules.Service39.Service39Api;
import modules.Service40.Service40Api;
import modules.Service43.Service43Api;
import modules.Service44.Service44Api;
import modules.Service48.Service48Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service38ClientFromService38")
public class Service38Client {
    @Autowired
    Service48Api service48Api;

    @Autowired
    Service44Api service44Api;

    @Autowired
    Service43Api service43Api;

    @Autowired
    Service40Api service40Api;

    @Autowired
    Service39Api service39Api;

    public String getService39Names() {
        String input = service39Api.getService39Names();
        return input;
    }

    public String getService40Names() {
        String input = service40Api.getService40Names();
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

    public String getService48Names() {
        String input = service48Api.getService48Names();
        return input;
    }
}