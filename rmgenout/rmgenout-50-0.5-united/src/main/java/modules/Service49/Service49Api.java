package modules.Service49;
import modules.Service49.rmgenout.Service49Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service49Api {
    @Autowired
    Service49Controller service49Controller;

    public String getService49Names() {
        return service49Controller.names();
    }
}