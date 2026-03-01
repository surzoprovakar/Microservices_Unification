package modules.Service1;
import modules.Service1.rmgenout.Service1Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service1Api {
    @Autowired
    Service1Controller service1Controller;

    public String getService1Names() {
        return service1Controller.names();
    }
}