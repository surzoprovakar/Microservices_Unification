package modules.Service46;
import modules.Service46.rmgenout.Service46Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service46Api {
    @Autowired
    Service46Controller service46Controller;

    public String getService46Names() {
        return service46Controller.names();
    }
}