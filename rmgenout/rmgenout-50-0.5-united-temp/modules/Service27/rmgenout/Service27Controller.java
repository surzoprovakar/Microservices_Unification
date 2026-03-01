package modules.Service27.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service27Controller {
    @Autowired
    private Service40Client service40Client;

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
    private Service34Client service34Client;

    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service33Client service33Client;

    @Autowired
    private Service31Client service31Client;

    @Autowired
    private Service42Client service42Client;

    public Service27Controller() {
    }

    @GetMapping("service27/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service40Client.getNames());
        names.add(service39Client.getNames());
        names.add(service49Client.getNames());
        names.add(service26Client.getNames());
        names.add(service28Client.getNames());
        names.add(service43Client.getNames());
        names.add(service37Client.getNames());
        names.add(service47Client.getNames());
        names.add(service41Client.getNames());
        names.add(service34Client.getNames());
        names.add(service45Client.getNames());
        names.add(service33Client.getNames());
        names.add(service31Client.getNames());
        names.add(service42Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}