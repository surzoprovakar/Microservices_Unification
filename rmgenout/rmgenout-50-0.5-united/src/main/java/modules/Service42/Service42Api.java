package modules.Service42;
import modules.Service42.rmgenout.Service42Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service42Api {
    @Autowired
    Service42Controller service42Controller;

    public String getService42Names() {
        return service42Controller.names();
    }
}