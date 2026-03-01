package modules.Service24.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service24Controller {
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
    private Service28Client service28Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service41Client service41Client;

    @Autowired
    private Service36Client service36Client;

    @Autowired
    private Service34Client service34Client;

    @Autowired
    private Service32Client service32Client;

    @Autowired
    private Service30Client service30Client;

    @Autowired
    private Service31Client service31Client;

    public Service24Controller() {
    }

    @GetMapping("service24/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service25Client.getNames());
        names.add(service38Client.getNames());
        names.add(service39Client.getNames());
        names.add(service49Client.getNames());
        names.add(service26Client.getNames());
        names.add(service28Client.getNames());
        names.add(service43Client.getNames());
        names.add(service37Client.getNames());
        names.add(service47Client.getNames());
        names.add(service41Client.getNames());
        names.add(service36Client.getNames());
        names.add(service34Client.getNames());
        names.add(service32Client.getNames());
        names.add(service30Client.getNames());
        names.add(service31Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}