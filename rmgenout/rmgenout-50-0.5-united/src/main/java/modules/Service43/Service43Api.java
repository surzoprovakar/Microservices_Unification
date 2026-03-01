package modules.Service43;
import modules.Service43.rmgenout.Service43Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service43Api {
    @Autowired
    Service43Controller service43Controller;

    public String getService43Names() {
        return service43Controller.names();
    }
}