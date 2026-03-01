package modules.Service8;
import modules.Service10.Service10Api;
import modules.Service11.Service11Api;
import modules.Service13.Service13Api;
import modules.Service15.Service15Api;
import modules.Service16.Service16Api;
import modules.Service17.Service17Api;
import modules.Service19.Service19Api;
import modules.Service20.Service20Api;
import modules.Service22.Service22Api;
import modules.Service6.Service6Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service8ClientFromService8")
public class Service8Client {
    @Autowired
    Service6Api service6Api;

    @Autowired
    Service22Api service22Api;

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
    Service13Api service13Api;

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

    public String getService13Names() {
        String input = service13Api.getService13Names();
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

    public String getService22Names() {
        String input = service22Api.getService22Names();
        return input;
    }

    public String getService6Names() {
        String input = service6Api.getService6Names();
        return input;
    }
}