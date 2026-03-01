package modules.Service9;
import modules.Service9.rmgenout.Service9Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service9Api {
    @Autowired
    Service9Controller service9Controller;

    public String getService9Names() {
        return service9Controller.names();
    }
}