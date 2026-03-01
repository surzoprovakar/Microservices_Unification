package modules.Service40;
import modules.Service39.Service39Api;
import modules.Service41.Service41Api;
import modules.Service44.Service44Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service40ClientFromService40")
public class Service40Client {
    @Autowired
    Service44Api service44Api;

    @Autowired
    Service41Api service41Api;

    @Autowired
    Service39Api service39Api;

    public String getService39Names() {
        String input = service39Api.getService39Names();
        return input;
    }

    public String getService41Names() {
        String input = service41Api.getService41Names();
        return input;
    }

    public String getService44Names() {
        String input = service44Api.getService44Names();
        return input;
    }
}