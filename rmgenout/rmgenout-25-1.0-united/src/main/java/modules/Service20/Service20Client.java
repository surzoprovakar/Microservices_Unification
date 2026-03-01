package modules.Service20;
import modules.Service21.Service21Api;
import modules.Service22.Service22Api;
import modules.Service23.Service23Api;
import modules.Service24.Service24Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service20ClientFromService20")
public class Service20Client {
    @Autowired
    Service24Api service24Api;

    @Autowired
    Service23Api service23Api;

    @Autowired
    Service22Api service22Api;

    @Autowired
    Service21Api service21Api;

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
}