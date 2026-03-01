package modules.Service48;
import modules.Service48.rmgenout.Service48Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service48Api {
    @Autowired
    Service48Controller service48Controller;

    public String getService48Names() {
        return service48Controller.names();
    }
}