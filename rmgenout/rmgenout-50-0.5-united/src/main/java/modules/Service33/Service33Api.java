package modules.Service33;
import modules.Service33.rmgenout.Service33Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service33Api {
    @Autowired
    Service33Controller service33Controller;

    public String getService33Names() {
        return service33Controller.names();
    }
}