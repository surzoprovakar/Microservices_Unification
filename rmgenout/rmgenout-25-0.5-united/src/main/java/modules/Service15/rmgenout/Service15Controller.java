package modules.Service15.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service15.Service15Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service15Controller {
    @Autowired
    Service15Client service15Client;

    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service14Client service14Client;

    @Autowired
    private Service21Client service21Client;

    @Autowired
    private Service22Client service22Client;

    public Service15Controller() {
    }

    @GetMapping("service15/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service15Client.getService19Names());
        names.add(service15Client.getService14Names());
        names.add(service15Client.getService21Names());
        names.add(service15Client.getService22Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}