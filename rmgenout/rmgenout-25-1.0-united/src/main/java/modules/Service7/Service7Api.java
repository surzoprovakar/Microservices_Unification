package modules.Service7;
import modules.Service7.rmgenout.Service7Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service7Api {
    @Autowired
    Service7Controller service7Controller;

    public String getService7Names() {
        return service7Controller.names();
    }
}