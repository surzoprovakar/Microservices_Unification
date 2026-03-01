package modules.Service30;
import modules.Service30.rmgenout.Service30Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service30Api {
    @Autowired
    Service30Controller service30Controller;

    public String getService30Names() {
        return service30Controller.names();
    }
}