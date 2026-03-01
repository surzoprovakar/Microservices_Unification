package modules.Service16.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service16.Service16Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service16Controller {
    @Autowired
    Service16Client service16Client;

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

    @Autowired
    private Service17Client service17Client;

    public Service16Controller() {
    }

    @GetMapping("service16/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service16Client.getService19Names());
        names.add(service16Client.getService18Names());
        names.add(service16Client.getService24Names());
        names.add(service16Client.getService20Names());
        names.add(service16Client.getService21Names());
        names.add(service16Client.getService22Names());
        names.add(service16Client.getService23Names());
        names.add(service16Client.getService17Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}