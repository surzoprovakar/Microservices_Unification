package modules.Service24;
import modules.Service24.rmgenout.Service24Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service24Api {
    @Autowired
    Service24Controller service24Controller;

    public String getService24Names() {
        return service24Controller.names();
    }
}