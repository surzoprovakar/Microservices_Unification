package modules.Service12.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service12Controller {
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
        names.add(service19Client.getNames());
        names.add(service40Client.getNames());
        names.add(service49Client.getNames());
        names.add(service28Client.getNames());
        names.add(service37Client.getNames());
        names.add(service16Client.getNames());
        names.add(service41Client.getNames());
        names.add(service36Client.getNames());
        names.add(service6Client.getNames());
        names.add(service44Client.getNames());
        names.add(service34Client.getNames());
        names.add(service11Client.getNames());
        names.add(service32Client.getNames());
        names.add(service18Client.getNames());
        names.add(service14Client.getNames());
        names.add(service22Client.getNames());
        names.add(service29Client.getNames());
        names.add(service35Client.getNames());
        names.add(service23Client.getNames());
        names.add(service42Client.getNames());
        names.add(service17Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}