package modules.Service11;
import modules.Service11.rmgenout.Service11Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service11Api {
    @Autowired
    Service11Controller service11Controller;

    public String getService11Names() {
        return service11Controller.names();
    }
}