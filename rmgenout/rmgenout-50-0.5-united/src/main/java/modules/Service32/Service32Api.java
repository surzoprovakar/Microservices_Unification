package modules.Service32;
import modules.Service32.rmgenout.Service32Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service32Api {
    @Autowired
    Service32Controller service32Controller;

    public String getService32Names() {
        return service32Controller.names();
    }
}