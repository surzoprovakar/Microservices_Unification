package modules.Service14.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service14.Service14Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service14Controller {
    @Autowired
    Service14Client service14Client;

    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service18Client service18Client;

    @Autowired
    private Service22Client service22Client;

    @Autowired
    private Service16Client service16Client;

    @Autowired
    private Service17Client service17Client;

    public Service14Controller() {
    }

    @GetMapping("service14/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service14Client.getService19Names());
        names.add(service14Client.getService18Names());
        names.add(service14Client.getService22Names());
        names.add(service14Client.getService16Names());
        names.add(service14Client.getService17Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}