package modules.Service34;
import modules.Service34.rmgenout.Service34Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service34Api {
    @Autowired
    Service34Controller service34Controller;

    public String getService34Names() {
        return service34Controller.names();
    }
}