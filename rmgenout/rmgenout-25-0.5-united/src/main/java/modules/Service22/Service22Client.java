package modules.Service22;
import modules.Service17.Service17Api;
import modules.Service18.Service18Api;
import modules.Service20.Service20Api;
import modules.Service21.Service21Api;
import modules.Service23.Service23Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service22ClientFromService22")
public class Service22Client {
    @Autowired
    Service23Api service23Api;

    @Autowired
    Service21Api service21Api;

    @Autowired
    Service20Api service20Api;

    @Autowired
    Service18Api service18Api;

    @Autowired
    Service17Api service17Api;

    public String getService17Names() {
        String input = service17Api.getService17Names();
        return input;
    }

    public String getService18Names() {
        String input = service18Api.getService18Names();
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
}