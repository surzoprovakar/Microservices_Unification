package modules.Service45;
import modules.Service45.rmgenout.Service45Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service45Api {
    @Autowired
    Service45Controller service45Controller;

    public String getService45Names() {
        return service45Controller.names();
    }
}