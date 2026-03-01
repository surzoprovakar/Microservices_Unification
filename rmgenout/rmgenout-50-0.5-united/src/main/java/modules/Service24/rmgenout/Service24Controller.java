package modules.Service24.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service24.Service24Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service24Controller {
    @Autowired
    Service24Client service24Client;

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
        names.add(service24Client.getService25Names());
        names.add(service24Client.getService38Names());
        names.add(service24Client.getService39Names());
        names.add(service24Client.getService49Names());
        names.add(service24Client.getService26Names());
        names.add(service24Client.getService28Names());
        names.add(service24Client.getService43Names());
        names.add(service24Client.getService37Names());
        names.add(service24Client.getService47Names());
        names.add(service24Client.getService41Names());
        names.add(service24Client.getService36Names());
        names.add(service24Client.getService34Names());
        names.add(service24Client.getService32Names());
        names.add(service24Client.getService30Names());
        names.add(service24Client.getService31Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}