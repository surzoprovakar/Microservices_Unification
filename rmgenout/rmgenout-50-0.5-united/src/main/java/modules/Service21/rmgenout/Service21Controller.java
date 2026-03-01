package modules.Service21.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service21.Service21Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service21Controller {
    @Autowired
    Service21Client service21Client;

    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service25Client service25Client;

    @Autowired
    private Service38Client service38Client;

    @Autowired
    private Service40Client service40Client;

    @Autowired
    private Service26Client service26Client;

    @Autowired
    private Service28Client service28Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service41Client service41Client;

    @Autowired
    private Service48Client service48Client;

    @Autowired
    private Service36Client service36Client;

    @Autowired
    private Service34Client service34Client;

    @Autowired
    private Service32Client service32Client;

    @Autowired
    private Service22Client service22Client;

    @Autowired
    private Service46Client service46Client;

    @Autowired
    private Service29Client service29Client;

    @Autowired
    private Service31Client service31Client;

    @Autowired
    private Service42Client service42Client;

    public Service21Controller() {
    }

    @GetMapping("service21/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service21Client.getService19Names());
        names.add(service21Client.getService25Names());
        names.add(service21Client.getService38Names());
        names.add(service21Client.getService40Names());
        names.add(service21Client.getService26Names());
        names.add(service21Client.getService28Names());
        names.add(service21Client.getService37Names());
        names.add(service21Client.getService47Names());
        names.add(service21Client.getService41Names());
        names.add(service21Client.getService48Names());
        names.add(service21Client.getService36Names());
        names.add(service21Client.getService34Names());
        names.add(service21Client.getService32Names());
        names.add(service21Client.getService22Names());
        names.add(service21Client.getService46Names());
        names.add(service21Client.getService29Names());
        names.add(service21Client.getService31Names());
        names.add(service21Client.getService42Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}