package modules.Service9.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service9Controller {
    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service12Client service12Client;

    @Autowired
    private Service11Client service11Client;

    @Autowired
    private Service10Client service10Client;

    @Autowired
    private Service14Client service14Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service13Client service13Client;

    @Autowired
    private Service6Client service6Client;

    public Service9Controller() {
    }

    @GetMapping("service9/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service19Client.getNames());
        names.add(service12Client.getNames());
        names.add(service11Client.getNames());
        names.add(service10Client.getNames());
        names.add(service14Client.getNames());
        names.add(service24Client.getNames());
        names.add(service13Client.getNames());
        names.add(service6Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}