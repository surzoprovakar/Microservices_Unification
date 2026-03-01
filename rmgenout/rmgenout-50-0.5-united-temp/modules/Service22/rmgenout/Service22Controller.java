package modules.Service22.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service22Controller {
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
        names.add(service25Client.getNames());
        names.add(service40Client.getNames());
        names.add(service24Client.getNames());
        names.add(service39Client.getNames());
        names.add(service49Client.getNames());
        names.add(service26Client.getNames());
        names.add(service37Client.getNames());
        names.add(service47Client.getNames());
        names.add(service48Client.getNames());
        names.add(service34Client.getNames());
        names.add(service45Client.getNames());
        names.add(service27Client.getNames());
        names.add(service30Client.getNames());
        names.add(service33Client.getNames());
        names.add(service35Client.getNames());
        names.add(service23Client.getNames());
        names.add(service31Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}