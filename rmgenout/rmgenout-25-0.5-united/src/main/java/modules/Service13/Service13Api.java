package modules.Service13;
import modules.Service13.rmgenout.Service13Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service13Api {
    @Autowired
    Service13Controller service13Controller;

    public String getService13Names() {
        return service13Controller.names();
    }
}