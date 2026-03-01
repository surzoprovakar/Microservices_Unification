package modules.Service27;
import modules.Service27.rmgenout.Service27Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service27Api {
    @Autowired
    Service27Controller service27Controller;

    public String getService27Names() {
        return service27Controller.names();
    }
}