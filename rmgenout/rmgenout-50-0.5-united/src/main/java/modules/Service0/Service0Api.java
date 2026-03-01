package modules.Service0;
import modules.Service0.rmgenout.Service0Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service0Api {
    @Autowired
    Service0Controller service0Controller;

    public String getService0Names() {
        return service0Controller.names();
    }
}