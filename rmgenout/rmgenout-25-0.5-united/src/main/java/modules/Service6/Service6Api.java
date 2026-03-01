package modules.Service6;
import modules.Service6.rmgenout.Service6Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service6Api {
    @Autowired
    Service6Controller service6Controller;

    public String getService6Names() {
        return service6Controller.names();
    }
}