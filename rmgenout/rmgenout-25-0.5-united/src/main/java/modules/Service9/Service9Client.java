package modules.Service9;
import modules.Service10.Service10Api;
import modules.Service11.Service11Api;
import modules.Service12.Service12Api;
import modules.Service13.Service13Api;
import modules.Service14.Service14Api;
import modules.Service19.Service19Api;
import modules.Service24.Service24Api;
import modules.Service6.Service6Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service9ClientFromService9")
public class Service9Client {
    @Autowired
    Service6Api service6Api;

    @Autowired
    Service24Api service24Api;

    @Autowired
    Service19Api service19Api;

    @Autowired
    Service14Api service14Api;

    @Autowired
    Service13Api service13Api;

    @Autowired
    Service12Api service12Api;

    @Autowired
    Service11Api service11Api;

    @Autowired
    Service10Api service10Api;

    public String getService10Names() {
        String input = service10Api.getService10Names();
        return input;
    }

    public String getService11Names() {
        String input = service11Api.getService11Names();
        return input;
    }

    public String getService12Names() {
        String input = service12Api.getService12Names();
        return input;
    }

    public String getService13Names() {
        String input = service13Api.getService13Names();
        return input;
    }

    public String getService14Names() {
        String input = service14Api.getService14Names();
        return input;
    }

    public String getService19Names() {
        String input = service19Api.getService19Names();
        return input;
    }

    public String getService24Names() {
        String input = service24Api.getService24Names();
        return input;
    }

    public String getService6Names() {
        String input = service6Api.getService6Names();
        return input;
    }
}