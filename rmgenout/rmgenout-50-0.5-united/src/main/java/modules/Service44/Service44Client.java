package modules.Service44;
import modules.Service39.Service39Api;
import modules.Service45.Service45Api;
import modules.Service49.Service49Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service44ClientFromService44")
public class Service44Client {
    @Autowired
    Service49Api service49Api;

    @Autowired
    Service45Api service45Api;

    @Autowired
    Service39Api service39Api;

    public String getService39Names() {
        String input = service39Api.getService39Names();
        return input;
    }

    public String getService45Names() {
        String input = service45Api.getService45Names();
        return input;
    }

    public String getService49Names() {
        String input = service49Api.getService49Names();
        return input;
    }
}