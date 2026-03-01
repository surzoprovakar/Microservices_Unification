package modules.Service19;
import modules.Service19.rmgenout.Service19Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service19Api {
    @Autowired
    Service19Controller service19Controller;

    public String getService19Names() {
        return service19Controller.names();
    }
}