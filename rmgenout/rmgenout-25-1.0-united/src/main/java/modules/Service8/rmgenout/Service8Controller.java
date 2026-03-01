package modules.Service8.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service8.Service8Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service8Controller {
    @Autowired
    Service8Client service8Client;

    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service10Client service10Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service15Client service15Client;

    @Autowired
    private Service16Client service16Client;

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
    private Service17Client service17Client;

    public Service8Controller() {
    }

    @GetMapping("service8/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service8Client.getService19Names());
        names.add(service8Client.getService10Names());
        names.add(service8Client.getService24Names());
        names.add(service8Client.getService15Names());
        names.add(service8Client.getService16Names());
        names.add(service8Client.getService12Names());
        names.add(service8Client.getService11Names());
        names.add(service8Client.getService18Names());
        names.add(service8Client.getService14Names());
        names.add(service8Client.getService9Names());
        names.add(service8Client.getService20Names());
        names.add(service8Client.getService21Names());
        names.add(service8Client.getService22Names());
        names.add(service8Client.getService13Names());
        names.add(service8Client.getService23Names());
        names.add(service8Client.getService17Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}