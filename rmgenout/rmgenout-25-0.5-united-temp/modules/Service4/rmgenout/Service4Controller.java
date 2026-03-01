package modules.Service4.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service4Controller {
    @Autowired
    private Service3Client service3Client;

    @Autowired
    private Service12Client service12Client;

    @Autowired
    private Service11Client service11Client;

    @Autowired
    private Service10Client service10Client;

    @Autowired
    private Service9Client service9Client;

    @Autowired
    private Service22Client service22Client;

    @Autowired
    private Service23Client service23Client;

    @Autowired
    private Service5Client service5Client;

    @Autowired
    private Service6Client service6Client;

    @Autowired
    private Service7Client service7Client;

    @Autowired
    private Service8Client service8Client;

    @Autowired
    private Service17Client service17Client;

    public Service4Controller() {
    }

    @GetMapping("service4/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service3Client.getNames());
        names.add(service12Client.getNames());
        names.add(service11Client.getNames());
        names.add(service10Client.getNames());
        names.add(service9Client.getNames());
        names.add(service22Client.getNames());
        names.add(service23Client.getNames());
        names.add(service5Client.getNames());
        names.add(service6Client.getNames());
        names.add(service7Client.getNames());
        names.add(service8Client.getNames());
        names.add(service17Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}