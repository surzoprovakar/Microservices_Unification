package modules.Service17.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service17.Service17Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service17Controller {
    @Autowired
    Service17Client service17Client;

    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service25Client service25Client;

    @Autowired
    private Service40Client service40Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service49Client service49Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service48Client service48Client;

    @Autowired
    private Service44Client service44Client;

    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service32Client service32Client;

    @Autowired
    private Service27Client service27Client;

    @Autowired
    private Service30Client service30Client;

    @Autowired
    private Service21Client service21Client;

    @Autowired
    private Service22Client service22Client;

    @Autowired
    private Service46Client service46Client;

    @Autowired
    private Service29Client service29Client;

    @Autowired
    private Service33Client service33Client;

    @Autowired
    private Service31Client service31Client;

    @Autowired
    private Service42Client service42Client;

    public Service17Controller() {
    }

    @GetMapping("service17/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service17Client.getService19Names());
        names.add(service17Client.getService25Names());
        names.add(service17Client.getService40Names());
        names.add(service17Client.getService24Names());
        names.add(service17Client.getService39Names());
        names.add(service17Client.getService49Names());
        names.add(service17Client.getService43Names());
        names.add(service17Client.getService37Names());
        names.add(service17Client.getService48Names());
        names.add(service17Client.getService44Names());
        names.add(service17Client.getService45Names());
        names.add(service17Client.getService32Names());
        names.add(service17Client.getService27Names());
        names.add(service17Client.getService30Names());
        names.add(service17Client.getService21Names());
        names.add(service17Client.getService22Names());
        names.add(service17Client.getService46Names());
        names.add(service17Client.getService29Names());
        names.add(service17Client.getService33Names());
        names.add(service17Client.getService31Names());
        names.add(service17Client.getService42Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}