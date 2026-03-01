package modules.Service41;
import modules.Service41.rmgenout.Service41Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service41Api {
    @Autowired
    Service41Controller service41Controller;

    public String getService41Names() {
        return service41Controller.names();
    }
}