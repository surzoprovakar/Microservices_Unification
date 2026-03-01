package modules.Service25.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service25Controller {
    @Autowired
    private Service32Client service32Client;

    @Autowired
    private Service38Client service38Client;

    @Autowired
    private Service40Client service40Client;

    @Autowired
    private Service26Client service26Client;

    @Autowired
    private Service28Client service28Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service29Client service29Client;

    @Autowired
    private Service33Client service33Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service41Client service41Client;

    @Autowired
    private Service36Client service36Client;

    public Service25Controller() {
    }

    @GetMapping("service25/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service32Client.getNames());
        names.add(service38Client.getNames());
        names.add(service40Client.getNames());
        names.add(service26Client.getNames());
        names.add(service28Client.getNames());
        names.add(service43Client.getNames());
        names.add(service29Client.getNames());
        names.add(service33Client.getNames());
        names.add(service37Client.getNames());
        names.add(service47Client.getNames());
        names.add(service41Client.getNames());
        names.add(service36Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}