package modules.Service6;
import modules.Service11.Service11Api;
import modules.Service13.Service13Api;
import modules.Service14.Service14Api;
import modules.Service17.Service17Api;
import modules.Service19.Service19Api;
import modules.Service20.Service20Api;
import modules.Service22.Service22Api;
import modules.Service23.Service23Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service6ClientFromService6")
public class Service6Client {
    @Autowired
    Service23Api service23Api;

    @Autowired
    Service22Api service22Api;

    @Autowired
    Service20Api service20Api;

    @Autowired
    Service19Api service19Api;

    @Autowired
    Service17Api service17Api;

    @Autowired
    Service14Api service14Api;

    @Autowired
    Service13Api service13Api;

    @Autowired
    Service11Api service11Api;

    public String getService11Names() {
        String input = service11Api.getService11Names();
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

    public String getService17Names() {
        String input = service17Api.getService17Names();
        return input;
    }

    public String getService19Names() {
        String input = service19Api.getService19Names();
        return input;
    }

    public String getService20Names() {
        String input = service20Api.getService20Names();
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