package modules.Service18;
import modules.Service18.rmgenout.Service18Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service18Api {
    @Autowired
    Service18Controller service18Controller;

    public String getService18Names() {
        return service18Controller.names();
    }
}