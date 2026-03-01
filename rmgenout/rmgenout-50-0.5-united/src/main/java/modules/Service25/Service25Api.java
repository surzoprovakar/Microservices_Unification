package modules.Service25;
import modules.Service25.rmgenout.Service25Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service25Api {
    @Autowired
    Service25Controller service25Controller;

    public String getService25Names() {
        return service25Controller.names();
    }
}