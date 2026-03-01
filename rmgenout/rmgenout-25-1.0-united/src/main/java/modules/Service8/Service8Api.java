package modules.Service8;
import modules.Service8.rmgenout.Service8Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service8Api {
    @Autowired
    Service8Controller service8Controller;

    public String getService8Names() {
        return service8Controller.names();
    }
}