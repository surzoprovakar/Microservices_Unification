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
    private Service19Client service19Client;

    @Autowired
    private Service38Client service38Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service41Client service41Client;

    @Autowired
    private Service36Client service36Client;

    @Autowired
    private Service6Client service6Client;

    @Autowired
    private Service44Client service44Client;

    @Autowired
    private Service34Client service34Client;

    @Autowired
    private Service30Client service30Client;

    @Autowired
    private Service20Client service20Client;

    @Autowired
    private Service35Client service35Client;

    @Autowired
    private Service31Client service31Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service26Client service26Client;

    @Autowired
    private Service28Client service28Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service16Client service16Client;

    @Autowired
    private Service7Client service7Client;

    @Autowired
    private Service8Client service8Client;

    @Autowired
    private Service12Client service12Client;

    @Autowired
    private Service32Client service32Client;

    @Autowired
    private Service14Client service14Client;

    @Autowired
    private Service29Client service29Client;

    @Autowired
    private Service33Client service33Client;

    @Autowired
    private Service13Client service13Client;

    @Autowired
    private Service42Client service42Client;

    public Service4Controller() {
    }

    @GetMapping("service4/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service19Client.getNames());
        names.add(service38Client.getNames());
        names.add(service24Client.getNames());
        names.add(service41Client.getNames());
        names.add(service36Client.getNames());
        names.add(service6Client.getNames());
        names.add(service44Client.getNames());
        names.add(service34Client.getNames());
        names.add(service30Client.getNames());
        names.add(service20Client.getNames());
        names.add(service35Client.getNames());
        names.add(service31Client.getNames());
        names.add(service39Client.getNames());
        names.add(service26Client.getNames());
        names.add(service28Client.getNames());
        names.add(service47Client.getNames());
        names.add(service16Client.getNames());
        names.add(service7Client.getNames());
        names.add(service8Client.getNames());
        names.add(service12Client.getNames());
        names.add(service32Client.getNames());
        names.add(service14Client.getNames());
        names.add(service29Client.getNames());
        names.add(service33Client.getNames());
        names.add(service13Client.getNames());
        names.add(service42Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}