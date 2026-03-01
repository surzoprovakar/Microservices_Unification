package modules.Service35;
import modules.Service35.rmgenout.Service35Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service35Api {
    @Autowired
    Service35Controller service35Controller;

    public String getService35Names() {
        return service35Controller.names();
    }
}