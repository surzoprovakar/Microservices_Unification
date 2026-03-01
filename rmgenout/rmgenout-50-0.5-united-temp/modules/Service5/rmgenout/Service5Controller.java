package modules.Service5.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service5Controller {
    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service25Client service25Client;

    @Autowired
    private Service38Client service38Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service49Client service49Client;

    @Autowired
    private Service26Client service26Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service16Client service16Client;

    @Autowired
    private Service0Client service0Client;

    @Autowired
    private Service41Client service41Client;

    @Autowired
    private Service48Client service48Client;

    @Autowired
    private Service11Client service11Client;

    @Autowired
    private Service32Client service32Client;

    @Autowired
    private Service27Client service27Client;

    @Autowired
    private Service18Client service18Client;

    @Autowired
    private Service21Client service21Client;

    @Autowired
    private Service46Client service46Client;

    @Autowired
    private Service29Client service29Client;

    @Autowired
    private Service13Client service13Client;

    public Service5Controller() {
    }

    @GetMapping("service5/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service19Client.getNames());
        names.add(service25Client.getNames());
        names.add(service38Client.getNames());
        names.add(service39Client.getNames());
        names.add(service49Client.getNames());
        names.add(service26Client.getNames());
        names.add(service37Client.getNames());
        names.add(service47Client.getNames());
        names.add(service16Client.getNames());
        names.add(service0Client.getNames());
        names.add(service41Client.getNames());
        names.add(service48Client.getNames());
        names.add(service11Client.getNames());
        names.add(service32Client.getNames());
        names.add(service27Client.getNames());
        names.add(service18Client.getNames());
        names.add(service21Client.getNames());
        names.add(service46Client.getNames());
        names.add(service29Client.getNames());
        names.add(service13Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}