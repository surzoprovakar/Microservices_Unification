package modules.Service12.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service12.Service12Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service12Controller {
    @Autowired
    Service12Client service12Client;

    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service14Client service14Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service20Client service20Client;

    @Autowired
    private Service22Client service22Client;

    @Autowired
    private Service15Client service15Client;

    public Service12Controller() {
    }

    @GetMapping("service12/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service12Client.getService19Names());
        names.add(service12Client.getService14Names());
        names.add(service12Client.getService24Names());
        names.add(service12Client.getService20Names());
        names.add(service12Client.getService22Names());
        names.add(service12Client.getService15Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}