package modules.Service22.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service22.Service22Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service22Controller {
    @Autowired
    Service22Client service22Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service23Client service23Client;

    public Service22Controller() {
    }

    @GetMapping("service22/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service22Client.getService24Names());
        names.add(service22Client.getService23Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}