package modules.Service18.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service18.Service18Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service18Controller {
    @Autowired
    Service18Client service18Client;

    @Autowired
    private Service19Client service19Client;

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

    public Service18Controller() {
    }

    @GetMapping("service18/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service18Client.getService19Names());
        names.add(service18Client.getService24Names());
        names.add(service18Client.getService20Names());
        names.add(service18Client.getService21Names());
        names.add(service18Client.getService22Names());
        names.add(service18Client.getService23Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}