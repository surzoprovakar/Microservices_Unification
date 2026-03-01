package modules.Service27.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service27.Service27Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service27Controller {
    @Autowired
    Service27Client service27Client;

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
        names.add(service27Client.getService40Names());
        names.add(service27Client.getService39Names());
        names.add(service27Client.getService49Names());
        names.add(service27Client.getService26Names());
        names.add(service27Client.getService28Names());
        names.add(service27Client.getService43Names());
        names.add(service27Client.getService37Names());
        names.add(service27Client.getService47Names());
        names.add(service27Client.getService41Names());
        names.add(service27Client.getService34Names());
        names.add(service27Client.getService45Names());
        names.add(service27Client.getService33Names());
        names.add(service27Client.getService31Names());
        names.add(service27Client.getService42Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}