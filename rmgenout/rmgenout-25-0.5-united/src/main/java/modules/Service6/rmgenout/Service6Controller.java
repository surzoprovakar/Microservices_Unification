package modules.Service6.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service6.Service6Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service6Controller {
    @Autowired
    Service6Client service6Client;

    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service11Client service11Client;

    @Autowired
    private Service14Client service14Client;

    @Autowired
    private Service20Client service20Client;

    @Autowired
    private Service22Client service22Client;

    @Autowired
    private Service13Client service13Client;

    @Autowired
    private Service23Client service23Client;

    @Autowired
    private Service17Client service17Client;

    public Service6Controller() {
    }

    @GetMapping("service6/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service6Client.getService19Names());
        names.add(service6Client.getService11Names());
        names.add(service6Client.getService14Names());
        names.add(service6Client.getService20Names());
        names.add(service6Client.getService22Names());
        names.add(service6Client.getService13Names());
        names.add(service6Client.getService23Names());
        names.add(service6Client.getService17Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}