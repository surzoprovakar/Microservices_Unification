package modules.Service29.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service29.Service29Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service29Controller {
    @Autowired
    Service29Client service29Client;

    @Autowired
    private Service34Client service34Client;

    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service38Client service38Client;

    @Autowired
    private Service27Client service27Client;

    @Autowired
    private Service30Client service30Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service49Client service49Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service33Client service33Client;

    @Autowired
    private Service35Client service35Client;

    @Autowired
    private Service31Client service31Client;

    @Autowired
    private Service41Client service41Client;

    public Service29Controller() {
    }

    @GetMapping("service29/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service29Client.getService34Names());
        names.add(service29Client.getService45Names());
        names.add(service29Client.getService38Names());
        names.add(service29Client.getService27Names());
        names.add(service29Client.getService30Names());
        names.add(service29Client.getService39Names());
        names.add(service29Client.getService49Names());
        names.add(service29Client.getService43Names());
        names.add(service29Client.getService33Names());
        names.add(service29Client.getService35Names());
        names.add(service29Client.getService31Names());
        names.add(service29Client.getService41Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}