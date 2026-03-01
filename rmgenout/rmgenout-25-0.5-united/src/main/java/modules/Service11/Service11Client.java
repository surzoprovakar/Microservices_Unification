package modules.Service11;
import modules.Service12.Service12Api;
import modules.Service13.Service13Api;
import modules.Service18.Service18Api;
import modules.Service19.Service19Api;
import modules.Service21.Service21Api;
import modules.Service22.Service22Api;
import modules.Service23.Service23Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service11ClientFromService11")
public class Service11Client {
    @Autowired
    Service23Api service23Api;

    @Autowired
    Service22Api service22Api;

    @Autowired
    Service21Api service21Api;

    @Autowired
    Service19Api service19Api;

    @Autowired
    Service18Api service18Api;

    @Autowired
    Service13Api service13Api;

    @Autowired
    Service12Api service12Api;

    public String getService12Names() {
        String input = service12Api.getService12Names();
        return input;
    }

    public String getService13Names() {
        String input = service13Api.getService13Names();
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

    public String getService21Names() {
        String input = service21Api.getService21Names();
        return input;
    }

    public String getService22Names() {
        String input = service22Api.getService22Names();
        return input;
    }

    public String getService23Names() {
        String input = service23Api.getService23Names();
        return input;
    }
}