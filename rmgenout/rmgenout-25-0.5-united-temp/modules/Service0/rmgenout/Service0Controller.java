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
    private Service11Client service11Client;

    @Autowired
    private Service10Client service10Client;

    @Autowired
    private Service18Client service18Client;

    @Autowired
    private Service20Client service20Client;

    @Autowired
    private Service2Client service2Client;

    @Autowired
    private Service1Client service1Client;

    @Autowired
    private Service16Client service16Client;

    @Autowired
    private Service6Client service6Client;

    @Autowired
    private Service8Client service8Client;

    public Service0Controller() {
    }

    @GetMapping("service0/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service3Client.getNames());
        names.add(service11Client.getNames());
        names.add(service10Client.getNames());
        names.add(service18Client.getNames());
        names.add(service20Client.getNames());
        names.add(service2Client.getNames());
        names.add(service1Client.getNames());
        names.add(service16Client.getNames());
        names.add(service6Client.getNames());
        names.add(service8Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}