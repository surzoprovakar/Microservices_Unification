package modules.Service17.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service17.Service17Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service17Controller {
    @Autowired
    Service17Client service17Client;

    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service18Client service18Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service20Client service20Client;

    @Autowired
    private Service21Client service21Client;

    @Autowired
    private Service22Client service22Client;

    @Autowired
    private Service23Client service23Client;

    public Service17Controller() {
    }

    @GetMapping("service17/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service17Client.getService19Names());
        names.add(service17Client.getService18Names());
        names.add(service17Client.getService24Names());
        names.add(service17Client.getService20Names());
        names.add(service17Client.getService21Names());
        names.add(service17Client.getService22Names());
        names.add(service17Client.getService23Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}