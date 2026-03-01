package modules.Service40;
import modules.Service40.rmgenout.Service40Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service40Api {
    @Autowired
    Service40Controller service40Controller;

    public String getService40Names() {
        return service40Controller.names();
    }
}