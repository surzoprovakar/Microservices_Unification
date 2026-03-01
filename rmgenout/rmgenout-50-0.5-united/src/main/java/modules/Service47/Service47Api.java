package modules.Service47;
import modules.Service47.rmgenout.Service47Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service47Api {
    @Autowired
    Service47Controller service47Controller;

    public String getService47Names() {
        return service47Controller.names();
    }
}