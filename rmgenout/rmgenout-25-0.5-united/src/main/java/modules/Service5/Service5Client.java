package modules.Service5;
import modules.Service10.Service10Api;
import modules.Service15.Service15Api;
import modules.Service16.Service16Api;
import modules.Service17.Service17Api;
import modules.Service19.Service19Api;
import modules.Service2.Service2Api;
import modules.Service20.Service20Api;
import modules.Service21.Service21Api;
import modules.Service23.Service23Api;
import modules.Service24.Service24Api;
import modules.Service6.Service6Api;
import modules.Service8.Service8Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service5ClientFromService5")
public class Service5Client {
    @Autowired
    Service8Api service8Api;

    @Autowired
    Service6Api service6Api;

    @Autowired
    Service2Api service2Api;

    @Autowired
    Service24Api service24Api;

    @Autowired
    Service23Api service23Api;

    @Autowired
    Service21Api service21Api;

    @Autowired
    Service20Api service20Api;

    @Autowired
    Service19Api service19Api;

    @Autowired
    Service17Api service17Api;

    @Autowired
    Service16Api service16Api;

    @Autowired
    Service15Api service15Api;

    @Autowired
    Service10Api service10Api;

    public String getService10Names() {
        String input = service10Api.getService10Names();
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

    public String getService21Names() {
        String input = service21Api.getService21Names();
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

    public String getService2Names() {
        String input = service2Api.getService2Names();
        return input;
    }

    public String getService6Names() {
        String input = service6Api.getService6Names();
        return input;
    }

    public String getService8Names() {
        String input = service8Api.getService8Names();
        return input;
    }
}