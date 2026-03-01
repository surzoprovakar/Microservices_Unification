package modules.Service43;
import modules.Service35.Service35Api;
import modules.Service39.Service39Api;
import modules.Service46.Service46Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service43ClientFromService43")
public class Service43Client {
    @Autowired
    Service46Api service46Api;

    @Autowired
    Service39Api service39Api;

    @Autowired
    Service35Api service35Api;

    public String getService35Names() {
        String input = service35Api.getService35Names();
        return input;
    }

    public String getService39Names() {
        String input = service39Api.getService39Names();
        return input;
    }

    public String getService46Names() {
        String input = service46Api.getService46Names();
        return input;
    }
}