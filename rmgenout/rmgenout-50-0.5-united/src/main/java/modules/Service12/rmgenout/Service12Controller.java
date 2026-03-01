package modules.Service12.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service12.Service12Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service12Controller {
    @Autowired
    Service12Client service12Client;

    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service40Client service40Client;

    @Autowired
    private Service49Client service49Client;

    @Autowired
    private Service28Client service28Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service16Client service16Client;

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
    private Service11Client service11Client;

    @Autowired
    private Service32Client service32Client;

    @Autowired
    private Service18Client service18Client;

    @Autowired
    private Service14Client service14Client;

    @Autowired
    private Service22Client service22Client;

    @Autowired
    private Service29Client service29Client;

    @Autowired
    private Service35Client service35Client;

    @Autowired
    private Service23Client service23Client;

    @Autowired
    private Service42Client service42Client;

    @Autowired
    private Service17Client service17Client;

    public Service12Controller() {
    }

    @GetMapping("service12/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service12Client.getService19Names());
        names.add(service12Client.getService40Names());
        names.add(service12Client.getService49Names());
        names.add(service12Client.getService28Names());
        names.add(service12Client.getService37Names());
        names.add(service12Client.getService16Names());
        names.add(service12Client.getService41Names());
        names.add(service12Client.getService36Names());
        names.add(service12Client.getService6Names());
        names.add(service12Client.getService44Names());
        names.add(service12Client.getService34Names());
        names.add(service12Client.getService11Names());
        names.add(service12Client.getService32Names());
        names.add(service12Client.getService18Names());
        names.add(service12Client.getService14Names());
        names.add(service12Client.getService22Names());
        names.add(service12Client.getService29Names());
        names.add(service12Client.getService35Names());
        names.add(service12Client.getService23Names());
        names.add(service12Client.getService42Names());
        names.add(service12Client.getService17Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}