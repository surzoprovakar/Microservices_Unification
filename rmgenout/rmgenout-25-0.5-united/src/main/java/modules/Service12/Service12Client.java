package modules.Service12;
import modules.Service14.Service14Api;
import modules.Service15.Service15Api;
import modules.Service19.Service19Api;
import modules.Service20.Service20Api;
import modules.Service22.Service22Api;
import modules.Service24.Service24Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service12ClientFromService12")
public class Service12Client {
    @Autowired
    Service24Api service24Api;

    @Autowired
    Service22Api service22Api;

    @Autowired
    Service20Api service20Api;

    @Autowired
    Service19Api service19Api;

    @Autowired
    Service15Api service15Api;

    @Autowired
    Service14Api service14Api;

    public String getService14Names() {
        String input = service14Api.getService14Names();
        return input;
    }

    public String getService15Names() {
        String input = service15Api.getService15Names();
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

    public String getService24Names() {
        String input = service24Api.getService24Names();
        return input;
    }
}