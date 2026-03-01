package modules.Service37;
import modules.Service37.rmgenout.Service37Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service37Api {
    @Autowired
    Service37Controller service37Controller;

    public String getService37Names() {
        return service37Controller.names();
    }
}