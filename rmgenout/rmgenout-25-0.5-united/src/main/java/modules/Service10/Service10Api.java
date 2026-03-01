package modules.Service10;
import modules.Service10.rmgenout.Service10Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service10Api {
    @Autowired
    Service10Controller service10Controller;

    public String getService10Names() {
        return service10Controller.names();
    }
}