package modules.Service39;
import modules.Service39.rmgenout.Service39Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service39Api {
    @Autowired
    Service39Controller service39Controller;

    public String getService39Names() {
        return service39Controller.names();
    }
}