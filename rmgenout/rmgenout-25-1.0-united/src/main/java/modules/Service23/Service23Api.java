package modules.Service23;
import modules.Service23.rmgenout.Service23Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service23Api {
    @Autowired
    Service23Controller service23Controller;

    public String getService23Names() {
        return service23Controller.names();
    }
}