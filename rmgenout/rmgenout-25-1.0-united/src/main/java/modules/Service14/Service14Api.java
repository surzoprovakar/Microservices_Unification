package modules.Service14;
import modules.Service14.rmgenout.Service14Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service14Api {
    @Autowired
    Service14Controller service14Controller;

    public String getService14Names() {
        return service14Controller.names();
    }
}