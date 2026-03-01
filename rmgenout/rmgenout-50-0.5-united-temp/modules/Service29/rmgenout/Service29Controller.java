package modules.Service29.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service29Controller {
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
        names.add(service34Client.getNames());
        names.add(service45Client.getNames());
        names.add(service38Client.getNames());
        names.add(service27Client.getNames());
        names.add(service30Client.getNames());
        names.add(service39Client.getNames());
        names.add(service49Client.getNames());
        names.add(service43Client.getNames());
        names.add(service33Client.getNames());
        names.add(service35Client.getNames());
        names.add(service31Client.getNames());
        names.add(service41Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}