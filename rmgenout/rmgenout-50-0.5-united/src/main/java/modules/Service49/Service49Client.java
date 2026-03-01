package modules.Service49;
import modules.Service48.Service48Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service49ClientFromService49")
public class Service49Client {
    @Autowired
    Service48Api service48Api;

    public String getService48Names() {
        String input = service48Api.getService48Names();
        return input;
    }
}