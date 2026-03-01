package modules.Service10.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service10.Service10Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service10Controller {
    @Autowired
    Service10Client service10Client;

    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service11Client service11Client;

    @Autowired
    private Service18Client service18Client;

    @Autowired
    private Service14Client service14Client;

    @Autowired
    private Service6Client service6Client;

    @Autowired
    private Service17Client service17Client;

    public Service10Controller() {
    }

    @GetMapping("service10/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service10Client.getService19Names());
        names.add(service10Client.getService11Names());
        names.add(service10Client.getService18Names());
        names.add(service10Client.getService14Names());
        names.add(service10Client.getService6Names());
        names.add(service10Client.getService17Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}