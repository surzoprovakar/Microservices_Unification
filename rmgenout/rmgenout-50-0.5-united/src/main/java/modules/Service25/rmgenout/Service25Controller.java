package modules.Service25.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service25.Service25Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service25Controller {
    @Autowired
    Service25Client service25Client;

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
        names.add(service25Client.getService32Names());
        names.add(service25Client.getService38Names());
        names.add(service25Client.getService40Names());
        names.add(service25Client.getService26Names());
        names.add(service25Client.getService28Names());
        names.add(service25Client.getService43Names());
        names.add(service25Client.getService29Names());
        names.add(service25Client.getService33Names());
        names.add(service25Client.getService37Names());
        names.add(service25Client.getService47Names());
        names.add(service25Client.getService41Names());
        names.add(service25Client.getService36Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}