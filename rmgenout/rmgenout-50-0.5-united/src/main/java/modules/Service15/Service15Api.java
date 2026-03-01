package modules.Service15;
import modules.Service15.rmgenout.Service15Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service15Api {
    @Autowired
    Service15Controller service15Controller;

    public String getService15Names() {
        return service15Controller.names();
    }
}