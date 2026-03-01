package modules.Service17.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service17Controller {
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
        names.add(service19Client.getNames());
        names.add(service25Client.getNames());
        names.add(service40Client.getNames());
        names.add(service24Client.getNames());
        names.add(service39Client.getNames());
        names.add(service49Client.getNames());
        names.add(service43Client.getNames());
        names.add(service37Client.getNames());
        names.add(service48Client.getNames());
        names.add(service44Client.getNames());
        names.add(service45Client.getNames());
        names.add(service32Client.getNames());
        names.add(service27Client.getNames());
        names.add(service30Client.getNames());
        names.add(service21Client.getNames());
        names.add(service22Client.getNames());
        names.add(service46Client.getNames());
        names.add(service29Client.getNames());
        names.add(service33Client.getNames());
        names.add(service31Client.getNames());
        names.add(service42Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}