package modules.Service12;
import modules.Service12.rmgenout.Service12Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service12Api {
    @Autowired
    Service12Controller service12Controller;

    public String getService12Names() {
        return service12Controller.names();
    }
}