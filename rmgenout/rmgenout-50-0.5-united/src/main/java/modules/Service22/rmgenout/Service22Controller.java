package modules.Service22.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service22.Service22Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service22Controller {
    @Autowired
    Service22Client service22Client;

    @Autowired
    private Service25Client service25Client;

    @Autowired
    private Service40Client service40Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service49Client service49Client;

    @Autowired
    private Service26Client service26Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service48Client service48Client;

    @Autowired
    private Service34Client service34Client;

    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service27Client service27Client;

    @Autowired
    private Service30Client service30Client;

    @Autowired
    private Service33Client service33Client;

    @Autowired
    private Service35Client service35Client;

    @Autowired
    private Service23Client service23Client;

    @Autowired
    private Service31Client service31Client;

    public Service22Controller() {
    }

    @GetMapping("service22/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service22Client.getService25Names());
        names.add(service22Client.getService40Names());
        names.add(service22Client.getService24Names());
        names.add(service22Client.getService39Names());
        names.add(service22Client.getService49Names());
        names.add(service22Client.getService26Names());
        names.add(service22Client.getService37Names());
        names.add(service22Client.getService47Names());
        names.add(service22Client.getService48Names());
        names.add(service22Client.getService34Names());
        names.add(service22Client.getService45Names());
        names.add(service22Client.getService27Names());
        names.add(service22Client.getService30Names());
        names.add(service22Client.getService33Names());
        names.add(service22Client.getService35Names());
        names.add(service22Client.getService23Names());
        names.add(service22Client.getService31Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}