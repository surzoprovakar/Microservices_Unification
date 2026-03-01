package modules.Service0.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service0Controller {
    @Autowired
    private Service3Client service3Client;

    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service10Client service10Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service2Client service2Client;

    @Autowired
    private Service1Client service1Client;

    @Autowired
    private Service15Client service15Client;

    @Autowired
    private Service16Client service16Client;

    @Autowired
    private Service5Client service5Client;

    @Autowired
    private Service6Client service6Client;

    @Autowired
    private Service7Client service7Client;

    @Autowired
    private Service8Client service8Client;

    @Autowired
    private Service12Client service12Client;

    @Autowired
    private Service11Client service11Client;

    @Autowired
    private Service18Client service18Client;

    @Autowired
    private Service14Client service14Client;

    @Autowired
    private Service9Client service9Client;

    @Autowired
    private Service20Client service20Client;

    @Autowired
    private Service21Client service21Client;

    @Autowired
    private Service22Client service22Client;

    @Autowired
    private Service13Client service13Client;

    @Autowired
    private Service23Client service23Client;

    @Autowired
    private Service4Client service4Client;

    @Autowired
    private Service17Client service17Client;

    public Service0Controller() {
    }

    @GetMapping("service0/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service3Client.getNames());
        names.add(service19Client.getNames());
        names.add(service10Client.getNames());
        names.add(service24Client.getNames());
        names.add(service2Client.getNames());
        names.add(service1Client.getNames());
        names.add(service15Client.getNames());
        names.add(service16Client.getNames());
        names.add(service5Client.getNames());
        names.add(service6Client.getNames());
        names.add(service7Client.getNames());
        names.add(service8Client.getNames());
        names.add(service12Client.getNames());
        names.add(service11Client.getNames());
        names.add(service18Client.getNames());
        names.add(service14Client.getNames());
        names.add(service9Client.getNames());
        names.add(service20Client.getNames());
        names.add(service21Client.getNames());
        names.add(service22Client.getNames());
        names.add(service13Client.getNames());
        names.add(service23Client.getNames());
        names.add(service4Client.getNames());
        names.add(service17Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}