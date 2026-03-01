package modules.Service2.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service2.Service2Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service2Controller {
    @Autowired
    Service2Client service2Client;

    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service11Client service11Client;

    @Autowired
    private Service10Client service10Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service9Client service9Client;

    @Autowired
    private Service20Client service20Client;

    @Autowired
    private Service21Client service21Client;

    @Autowired
    private Service22Client service22Client;

    @Autowired
    private Service15Client service15Client;

    @Autowired
    private Service16Client service16Client;

    @Autowired
    private Service23Client service23Client;

    @Autowired
    private Service6Client service6Client;

    public Service2Controller() {
    }

    @GetMapping("service2/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service2Client.getService19Names());
        names.add(service2Client.getService11Names());
        names.add(service2Client.getService10Names());
        names.add(service2Client.getService24Names());
        names.add(service2Client.getService9Names());
        names.add(service2Client.getService20Names());
        names.add(service2Client.getService21Names());
        names.add(service2Client.getService22Names());
        names.add(service2Client.getService15Names());
        names.add(service2Client.getService16Names());
        names.add(service2Client.getService23Names());
        names.add(service2Client.getService6Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}