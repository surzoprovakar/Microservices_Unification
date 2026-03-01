package modules.Service2;
import modules.Service10.Service10Api;
import modules.Service11.Service11Api;
import modules.Service15.Service15Api;
import modules.Service16.Service16Api;
import modules.Service19.Service19Api;
import modules.Service20.Service20Api;
import modules.Service21.Service21Api;
import modules.Service22.Service22Api;
import modules.Service23.Service23Api;
import modules.Service24.Service24Api;
import modules.Service6.Service6Api;
import modules.Service9.Service9Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service2ClientFromService2")
public class Service2Client {
    @Autowired
    Service9Api service9Api;

    @Autowired
    Service6Api service6Api;

    @Autowired
    Service24Api service24Api;

    @Autowired
    Service23Api service23Api;

    @Autowired
    Service22Api service22Api;

    @Autowired
    Service21Api service21Api;

    @Autowired
    Service20Api service20Api;

    @Autowired
    Service19Api service19Api;

    @Autowired
    Service16Api service16Api;

    @Autowired
    Service15Api service15Api;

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

    public String getService15Names() {
        String input = service15Api.getService15Names();
        return input;
    }

    public String getService16Names() {
        String input = service16Api.getService16Names();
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

    public String getService24Names() {
        String input = service24Api.getService24Names();
        return input;
    }

    public String getService6Names() {
        String input = service6Api.getService6Names();
        return input;
    }

    public String getService9Names() {
        String input = service9Api.getService9Names();
        return input;
    }
}