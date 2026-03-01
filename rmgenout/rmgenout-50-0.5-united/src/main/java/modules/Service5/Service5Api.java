package modules.Service5;
import modules.Service5.rmgenout.Service5Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service5Api {
    @Autowired
    Service5Controller service5Controller;

    public String getService5Names() {
        return service5Controller.names();
    }
}