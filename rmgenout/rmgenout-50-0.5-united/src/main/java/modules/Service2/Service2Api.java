package modules.Service2;
import modules.Service2.rmgenout.Service2Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service2Api {
    @Autowired
    Service2Controller service2Controller;

    public String getService2Names() {
        return service2Controller.names();
    }
}