package modules.Service3;
import modules.Service3.rmgenout.Service3Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service3Api {
    @Autowired
    Service3Controller service3Controller;

    public String getService3Names() {
        return service3Controller.names();
    }
}