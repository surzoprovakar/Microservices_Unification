package modules.Service35;
import modules.Service40.Service40Api;
import modules.Service44.Service44Api;
import modules.Service45.Service45Api;
import modules.Service46.Service46Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service35ClientFromService35")
public class Service35Client {
    @Autowired
    Service46Api service46Api;

    @Autowired
    Service45Api service45Api;

    @Autowired
    Service44Api service44Api;

    @Autowired
    Service40Api service40Api;

    public String getService40Names() {
        String input = service40Api.getService40Names();
        return input;
    }

    public String getService44Names() {
        String input = service44Api.getService44Names();
        return input;
    }

    public String getService45Names() {
        String input = service45Api.getService45Names();
        return input;
    }

    public String getService46Names() {
        String input = service46Api.getService46Names();
        return input;
    }
}