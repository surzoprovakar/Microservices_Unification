package modules.Service19.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service19.Service19Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service19Controller {
    @Autowired
    Service19Client service19Client;

    @Autowired
    private Service38Client service38Client;

    @Autowired
    private Service40Client service40Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service26Client service26Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service41Client service41Client;

    @Autowired
    private Service36Client service36Client;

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
    private Service20Client service20Client;

    @Autowired
    private Service22Client service22Client;

    @Autowired
    private Service46Client service46Client;

    @Autowired
    private Service33Client service33Client;

    @Autowired
    private Service23Client service23Client;

    @Autowired
    private Service31Client service31Client;

    public Service19Controller() {
    }

    @GetMapping("service19/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service19Client.getService38Names());
        names.add(service19Client.getService40Names());
        names.add(service19Client.getService39Names());
        names.add(service19Client.getService26Names());
        names.add(service19Client.getService37Names());
        names.add(service19Client.getService47Names());
        names.add(service19Client.getService41Names());
        names.add(service19Client.getService36Names());
        names.add(service19Client.getService44Names());
        names.add(service19Client.getService45Names());
        names.add(service19Client.getService32Names());
        names.add(service19Client.getService27Names());
        names.add(service19Client.getService30Names());
        names.add(service19Client.getService20Names());
        names.add(service19Client.getService22Names());
        names.add(service19Client.getService46Names());
        names.add(service19Client.getService33Names());
        names.add(service19Client.getService23Names());
        names.add(service19Client.getService31Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}