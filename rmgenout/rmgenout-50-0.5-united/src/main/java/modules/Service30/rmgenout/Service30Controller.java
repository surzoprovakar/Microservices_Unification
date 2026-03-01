package modules.Service30.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service30.Service30Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service30Controller {
    @Autowired
    Service30Client service30Client;

    @Autowired
    private Service38Client service38Client;

    @Autowired
    private Service27Client service27Client;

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
    private Service44Client service44Client;

    public Service30Controller() {
    }

    @GetMapping("service30/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service30Client.getService38Names());
        names.add(service30Client.getService27Names());
        names.add(service30Client.getService40Names());
        names.add(service30Client.getService26Names());
        names.add(service30Client.getService28Names());
        names.add(service30Client.getService37Names());
        names.add(service30Client.getService47Names());
        names.add(service30Client.getService41Names());
        names.add(service30Client.getService44Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}