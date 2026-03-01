package modules.Service4;
import modules.Service4.rmgenout.Service4Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service4Api {
    @Autowired
    Service4Controller service4Controller;

    public String getService4Names() {
        return service4Controller.names();
    }
}