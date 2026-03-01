package modules.Service37.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service37.Service37Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service37Controller {
    @Autowired
    Service37Client service37Client;

    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service38Client service38Client;

    @Autowired
    private Service49Client service49Client;

    @Autowired
    private Service28Client service28Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service35Client service35Client;

    @Autowired
    private Service41Client service41Client;

    @Autowired
    private Service42Client service42Client;

    @Autowired
    private Service48Client service48Client;

    public Service37Controller() {
    }

    @GetMapping("service37/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service37Client.getService45Names());
        names.add(service37Client.getService38Names());
        names.add(service37Client.getService49Names());
        names.add(service37Client.getService28Names());
        names.add(service37Client.getService43Names());
        names.add(service37Client.getService35Names());
        names.add(service37Client.getService41Names());
        names.add(service37Client.getService42Names());
        names.add(service37Client.getService48Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}