package modules.Service44;
import modules.Service44.rmgenout.Service44Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service44Api {
    @Autowired
    Service44Controller service44Controller;

    public String getService44Names() {
        return service44Controller.names();
    }
}