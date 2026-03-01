package modules.Service29;
import modules.Service29.rmgenout.Service29Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service29Api {
    @Autowired
    Service29Controller service29Controller;

    public String getService29Names() {
        return service29Controller.names();
    }
}