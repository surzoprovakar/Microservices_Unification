package modules.Service28;
import modules.Service28.rmgenout.Service28Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service28Api {
    @Autowired
    Service28Controller service28Controller;

    public String getService28Names() {
        return service28Controller.names();
    }
}