package modules.Service10.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service10Controller {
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
        names.add(service19Client.getNames());
        names.add(service11Client.getNames());
        names.add(service18Client.getNames());
        names.add(service14Client.getNames());
        names.add(service6Client.getNames());
        names.add(service17Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}