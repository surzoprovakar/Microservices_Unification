package modules.Service3.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service3Controller {
    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service38Client service38Client;

    @Autowired
    private Service2Client service2Client;

    @Autowired
    private Service41Client service41Client;

    @Autowired
    private Service36Client service36Client;

    @Autowired
    private Service44Client service44Client;

    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service20Client service20Client;

    @Autowired
    private Service35Client service35Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service26Client service26Client;

    @Autowired
    private Service28Client service28Client;

    @Autowired
    private Service15Client service15Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service5Client service5Client;

    @Autowired
    private Service8Client service8Client;

    @Autowired
    private Service11Client service11Client;

    @Autowired
    private Service32Client service32Client;

    @Autowired
    private Service27Client service27Client;

    @Autowired
    private Service14Client service14Client;

    @Autowired
    private Service9Client service9Client;

    @Autowired
    private Service29Client service29Client;

    @Autowired
    private Service33Client service33Client;

    @Autowired
    private Service42Client service42Client;

    public Service3Controller() {
    }

    @GetMapping("service3/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service19Client.getNames());
        names.add(service38Client.getNames());
        names.add(service2Client.getNames());
        names.add(service41Client.getNames());
        names.add(service36Client.getNames());
        names.add(service44Client.getNames());
        names.add(service45Client.getNames());
        names.add(service20Client.getNames());
        names.add(service35Client.getNames());
        names.add(service39Client.getNames());
        names.add(service26Client.getNames());
        names.add(service28Client.getNames());
        names.add(service15Client.getNames());
        names.add(service43Client.getNames());
        names.add(service37Client.getNames());
        names.add(service5Client.getNames());
        names.add(service8Client.getNames());
        names.add(service11Client.getNames());
        names.add(service32Client.getNames());
        names.add(service27Client.getNames());
        names.add(service14Client.getNames());
        names.add(service9Client.getNames());
        names.add(service29Client.getNames());
        names.add(service33Client.getNames());
        names.add(service42Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}