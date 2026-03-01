package modules.Service19.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service19.Service19Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service19Controller {
    @Autowired
    Service19Client service19Client;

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

    @Autowired
    private Service17Client service17Client;

    public Service19Controller() {
    }

    @GetMapping("service19/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service19Client.getService18Names());
        names.add(service19Client.getService24Names());
        names.add(service19Client.getService20Names());
        names.add(service19Client.getService21Names());
        names.add(service19Client.getService22Names());
        names.add(service19Client.getService23Names());
        names.add(service19Client.getService17Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}