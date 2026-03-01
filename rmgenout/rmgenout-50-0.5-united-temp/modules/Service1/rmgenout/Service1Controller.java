package modules.Service1.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service1Controller {
    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service41Client service41Client;

    @Autowired
    private Service6Client service6Client;

    @Autowired
    private Service34Client service34Client;

    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service20Client service20Client;

    @Autowired
    private Service46Client service46Client;

    @Autowired
    private Service35Client service35Client;

    @Autowired
    private Service4Client service4Client;

    @Autowired
    private Service10Client service10Client;

    @Autowired
    private Service26Client service26Client;

    @Autowired
    private Service28Client service28Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service16Client service16Client;

    @Autowired
    private Service0Client service0Client;

    @Autowired
    private Service5Client service5Client;

    @Autowired
    private Service8Client service8Client;

    @Autowired
    private Service12Client service12Client;

    @Autowired
    private Service11Client service11Client;

    @Autowired
    private Service32Client service32Client;

    @Autowired
    private Service22Client service22Client;

    @Autowired
    private Service29Client service29Client;

    @Autowired
    private Service33Client service33Client;

    @Autowired
    private Service13Client service13Client;

    @Autowired
    private Service23Client service23Client;

    public Service1Controller() {
    }

    @GetMapping("service1/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service19Client.getNames());
        names.add(service24Client.getNames());
        names.add(service41Client.getNames());
        names.add(service6Client.getNames());
        names.add(service34Client.getNames());
        names.add(service45Client.getNames());
        names.add(service20Client.getNames());
        names.add(service46Client.getNames());
        names.add(service35Client.getNames());
        names.add(service4Client.getNames());
        names.add(service10Client.getNames());
        names.add(service26Client.getNames());
        names.add(service28Client.getNames());
        names.add(service37Client.getNames());
        names.add(service47Client.getNames());
        names.add(service16Client.getNames());
        names.add(service0Client.getNames());
        names.add(service5Client.getNames());
        names.add(service8Client.getNames());
        names.add(service12Client.getNames());
        names.add(service11Client.getNames());
        names.add(service32Client.getNames());
        names.add(service22Client.getNames());
        names.add(service29Client.getNames());
        names.add(service33Client.getNames());
        names.add(service13Client.getNames());
        names.add(service23Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}