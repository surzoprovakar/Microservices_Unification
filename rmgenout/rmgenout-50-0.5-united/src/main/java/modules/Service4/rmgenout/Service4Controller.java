package modules.Service4.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service4.Service4Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service4Controller {
    @Autowired
    Service4Client service4Client;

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
        names.add(service4Client.getService19Names());
        names.add(service4Client.getService38Names());
        names.add(service4Client.getService24Names());
        names.add(service4Client.getService41Names());
        names.add(service4Client.getService36Names());
        names.add(service4Client.getService6Names());
        names.add(service4Client.getService44Names());
        names.add(service4Client.getService34Names());
        names.add(service4Client.getService30Names());
        names.add(service4Client.getService20Names());
        names.add(service4Client.getService35Names());
        names.add(service4Client.getService31Names());
        names.add(service4Client.getService39Names());
        names.add(service4Client.getService26Names());
        names.add(service4Client.getService28Names());
        names.add(service4Client.getService47Names());
        names.add(service4Client.getService16Names());
        names.add(service4Client.getService7Names());
        names.add(service4Client.getService8Names());
        names.add(service4Client.getService12Names());
        names.add(service4Client.getService32Names());
        names.add(service4Client.getService14Names());
        names.add(service4Client.getService29Names());
        names.add(service4Client.getService33Names());
        names.add(service4Client.getService13Names());
        names.add(service4Client.getService42Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}