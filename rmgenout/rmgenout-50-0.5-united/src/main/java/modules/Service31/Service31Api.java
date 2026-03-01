package modules.Service31;
import modules.Service31.rmgenout.Service31Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service31Api {
    @Autowired
    Service31Controller service31Controller;

    public String getService31Names() {
        return service31Controller.names();
    }
}