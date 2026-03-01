package modules.Service0.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service0.Service0Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service0Controller {
    @Autowired
    Service0Client service0Client;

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
        names.add(service0Client.getService3Names());
        names.add(service0Client.getService11Names());
        names.add(service0Client.getService10Names());
        names.add(service0Client.getService18Names());
        names.add(service0Client.getService20Names());
        names.add(service0Client.getService2Names());
        names.add(service0Client.getService1Names());
        names.add(service0Client.getService16Names());
        names.add(service0Client.getService6Names());
        names.add(service0Client.getService8Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}