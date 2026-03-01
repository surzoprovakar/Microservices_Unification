package modules.Service2.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service2Controller {
    @Autowired
    private Service38Client service38Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service44Client service44Client;

    @Autowired
    private Service34Client service34Client;

    @Autowired
    private Service30Client service30Client;

    @Autowired
    private Service21Client service21Client;

    @Autowired
    private Service10Client service10Client;

    @Autowired
    private Service40Client service40Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service26Client service26Client;

    @Autowired
    private Service28Client service28Client;

    @Autowired
    private Service1Client service1Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service16Client service16Client;

    @Autowired
    private Service0Client service0Client;

    @Autowired
    private Service48Client service48Client;

    @Autowired
    private Service7Client service7Client;

    @Autowired
    private Service12Client service12Client;

    @Autowired
    private Service11Client service11Client;

    @Autowired
    private Service32Client service32Client;

    @Autowired
    private Service27Client service27Client;

    @Autowired
    private Service18Client service18Client;

    @Autowired
    private Service14Client service14Client;

    @Autowired
    private Service22Client service22Client;

    @Autowired
    private Service29Client service29Client;

    @Autowired
    private Service33Client service33Client;

    @Autowired
    private Service13Client service13Client;

    @Autowired
    private Service42Client service42Client;

    @Autowired
    private Service17Client service17Client;

    public Service2Controller() {
    }

    @GetMapping("service2/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service38Client.getNames());
        names.add(service24Client.getNames());
        names.add(service44Client.getNames());
        names.add(service34Client.getNames());
        names.add(service30Client.getNames());
        names.add(service21Client.getNames());
        names.add(service10Client.getNames());
        names.add(service40Client.getNames());
        names.add(service39Client.getNames());
        names.add(service26Client.getNames());
        names.add(service28Client.getNames());
        names.add(service1Client.getNames());
        names.add(service43Client.getNames());
        names.add(service47Client.getNames());
        names.add(service16Client.getNames());
        names.add(service0Client.getNames());
        names.add(service48Client.getNames());
        names.add(service7Client.getNames());
        names.add(service12Client.getNames());
        names.add(service11Client.getNames());
        names.add(service32Client.getNames());
        names.add(service27Client.getNames());
        names.add(service18Client.getNames());
        names.add(service14Client.getNames());
        names.add(service22Client.getNames());
        names.add(service29Client.getNames());
        names.add(service33Client.getNames());
        names.add(service13Client.getNames());
        names.add(service42Client.getNames());
        names.add(service17Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}