package modules.Service10;
import modules.Service11.Service11Api;
import modules.Service14.Service14Api;
import modules.Service17.Service17Api;
import modules.Service18.Service18Api;
import modules.Service19.Service19Api;
import modules.Service6.Service6Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service10ClientFromService10")
public class Service10Client {
    @Autowired
    Service6Api service6Api;

    @Autowired
    Service19Api service19Api;

    @Autowired
    Service18Api service18Api;

    @Autowired
    Service17Api service17Api;

    @Autowired
    Service14Api service14Api;

    @Autowired
    Service11Api service11Api;

    public String getService11Names() {
        String input = service11Api.getService11Names();
        return input;
    }

    public String getService14Names() {
        String input = service14Api.getService14Names();
        return input;
    }

    public String getService17Names() {
        String input = service17Api.getService17Names();
        return input;
    }

    public String getService18Names() {
        String input = service18Api.getService18Names();
        return input;
    }

    public String getService19Names() {
        String input = service19Api.getService19Names();
        return input;
    }

    public String getService6Names() {
        String input = service6Api.getService6Names();
        return input;
    }
}