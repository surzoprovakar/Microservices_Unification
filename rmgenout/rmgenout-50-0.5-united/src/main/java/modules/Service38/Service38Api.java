package modules.Service38;
import modules.Service38.rmgenout.Service38Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service38Api {
    @Autowired
    Service38Controller service38Controller;

    public String getService38Names() {
        return service38Controller.names();
    }
}