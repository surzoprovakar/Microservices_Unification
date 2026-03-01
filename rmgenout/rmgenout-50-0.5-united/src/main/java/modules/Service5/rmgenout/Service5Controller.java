package modules.Service5.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service5.Service5Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service5Controller {
    @Autowired
    Service5Client service5Client;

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
        names.add(service5Client.getService19Names());
        names.add(service5Client.getService25Names());
        names.add(service5Client.getService38Names());
        names.add(service5Client.getService39Names());
        names.add(service5Client.getService49Names());
        names.add(service5Client.getService26Names());
        names.add(service5Client.getService37Names());
        names.add(service5Client.getService47Names());
        names.add(service5Client.getService16Names());
        names.add(service5Client.getService0Names());
        names.add(service5Client.getService41Names());
        names.add(service5Client.getService48Names());
        names.add(service5Client.getService11Names());
        names.add(service5Client.getService32Names());
        names.add(service5Client.getService27Names());
        names.add(service5Client.getService18Names());
        names.add(service5Client.getService21Names());
        names.add(service5Client.getService46Names());
        names.add(service5Client.getService29Names());
        names.add(service5Client.getService13Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}