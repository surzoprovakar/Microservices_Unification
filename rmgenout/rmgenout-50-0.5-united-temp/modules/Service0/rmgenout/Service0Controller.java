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
    private Service25Client service25Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service49Client service49Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service41Client service41Client;

    @Autowired
    private Service48Client service48Client;

    @Autowired
    private Service6Client service6Client;

    @Autowired
    private Service7Client service7Client;

    @Autowired
    private Service8Client service8Client;

    @Autowired
    private Service44Client service44Client;

    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service32Client service32Client;

    @Autowired
    private Service18Client service18Client;

    @Autowired
    private Service20Client service20Client;

    @Autowired
    private Service21Client service21Client;

    @Autowired
    private Service46Client service46Client;

    @Autowired
    private Service33Client service33Client;

    @Autowired
    private Service35Client service35Client;

    @Autowired
    private Service23Client service23Client;

    @Autowired
    private Service4Client service4Client;

    @Autowired
    private Service31Client service31Client;

    @Autowired
    private Service17Client service17Client;

    public Service0Controller() {
    }

    @GetMapping("service0/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service25Client.getNames());
        names.add(service24Client.getNames());
        names.add(service49Client.getNames());
        names.add(service43Client.getNames());
        names.add(service47Client.getNames());
        names.add(service41Client.getNames());
        names.add(service48Client.getNames());
        names.add(service6Client.getNames());
        names.add(service7Client.getNames());
        names.add(service8Client.getNames());
        names.add(service44Client.getNames());
        names.add(service45Client.getNames());
        names.add(service32Client.getNames());
        names.add(service18Client.getNames());
        names.add(service20Client.getNames());
        names.add(service21Client.getNames());
        names.add(service46Client.getNames());
        names.add(service33Client.getNames());
        names.add(service35Client.getNames());
        names.add(service23Client.getNames());
        names.add(service4Client.getNames());
        names.add(service31Client.getNames());
        names.add(service17Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}