package modules.Service23.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service23Controller {
    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service17Client service17Client;

    public Service23Controller() {
    }

    @GetMapping("service23/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service24Client.getNames());
        names.add(service17Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}