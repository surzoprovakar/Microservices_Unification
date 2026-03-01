package modules.Service20;
import modules.Service20.rmgenout.Service20Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service20Api {
    @Autowired
    Service20Controller service20Controller;

    public String getService20Names() {
        return service20Controller.names();
    }
}