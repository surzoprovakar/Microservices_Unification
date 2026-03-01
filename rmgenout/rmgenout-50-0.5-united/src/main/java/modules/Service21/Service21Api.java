package modules.Service21;
import modules.Service21.rmgenout.Service21Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service21Api {
    @Autowired
    Service21Controller service21Controller;

    public String getService21Names() {
        return service21Controller.names();
    }
}