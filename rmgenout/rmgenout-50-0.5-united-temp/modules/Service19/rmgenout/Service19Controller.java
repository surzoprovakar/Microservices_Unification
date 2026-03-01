package modules.Service19.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service19Controller {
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
        names.add(service38Client.getNames());
        names.add(service40Client.getNames());
        names.add(service39Client.getNames());
        names.add(service26Client.getNames());
        names.add(service37Client.getNames());
        names.add(service47Client.getNames());
        names.add(service41Client.getNames());
        names.add(service36Client.getNames());
        names.add(service44Client.getNames());
        names.add(service45Client.getNames());
        names.add(service32Client.getNames());
        names.add(service27Client.getNames());
        names.add(service30Client.getNames());
        names.add(service20Client.getNames());
        names.add(service22Client.getNames());
        names.add(service46Client.getNames());
        names.add(service33Client.getNames());
        names.add(service23Client.getNames());
        names.add(service31Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}