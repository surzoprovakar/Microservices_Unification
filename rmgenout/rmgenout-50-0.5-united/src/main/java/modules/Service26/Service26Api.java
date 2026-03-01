package modules.Service26;
import modules.Service26.rmgenout.Service26Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service26Api {
    @Autowired
    Service26Controller service26Controller;

    public String getService26Names() {
        return service26Controller.names();
    }
}