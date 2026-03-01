package modules.Service15;
import modules.Service14.Service14Api;
import modules.Service19.Service19Api;
import modules.Service21.Service21Api;
import modules.Service22.Service22Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service15ClientFromService15")
public class Service15Client {
    @Autowired
    Service22Api service22Api;

    @Autowired
    Service21Api service21Api;

    @Autowired
    Service19Api service19Api;

    @Autowired
    Service14Api service14Api;

    public String getService14Names() {
        String input = service14Api.getService14Names();
        return input;
    }

    public String getService19Names() {
        String input = service19Api.getService19Names();
        return input;
    }

    public String getService21Names() {
        String input = service21Api.getService21Names();
        return input;
    }

    public String getService22Names() {
        String input = service22Api.getService22Names();
        return input;
    }
}