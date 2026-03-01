package modules.Service17;
import modules.Service17.rmgenout.Service17Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service17Api {
    @Autowired
    Service17Controller service17Controller;

    public String getService17Names() {
        return service17Controller.names();
    }
}