package modules.Service36;
import modules.Service36.rmgenout.Service36Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service36Api {
    @Autowired
    Service36Controller service36Controller;

    public String getService36Names() {
        return service36Controller.names();
    }
}