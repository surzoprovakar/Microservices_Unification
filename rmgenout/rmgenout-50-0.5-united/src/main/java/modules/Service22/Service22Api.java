package modules.Service22;
import modules.Service22.rmgenout.Service22Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service22Api {
    @Autowired
    Service22Controller service22Controller;

    public String getService22Names() {
        return service22Controller.names();
    }
}