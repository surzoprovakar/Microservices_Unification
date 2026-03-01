package modules.Service16;
import modules.Service16.rmgenout.Service16Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service16Api {
    @Autowired
    Service16Controller service16Controller;

    public String getService16Names() {
        return service16Controller.names();
    }
}