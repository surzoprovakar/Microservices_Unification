package modules.Service14;
import modules.Service16.Service16Api;
import modules.Service17.Service17Api;
import modules.Service18.Service18Api;
import modules.Service19.Service19Api;
import modules.Service22.Service22Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service14ClientFromService14")
public class Service14Client {
    @Autowired
    Service22Api service22Api;

    @Autowired
    Service19Api service19Api;

    @Autowired
    Service18Api service18Api;

    @Autowired
    Service17Api service17Api;

    @Autowired
    Service16Api service16Api;

    public String getService16Names() {
        String input = service16Api.getService16Names();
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

    public String getService22Names() {
        String input = service22Api.getService22Names();
        return input;
    }
}