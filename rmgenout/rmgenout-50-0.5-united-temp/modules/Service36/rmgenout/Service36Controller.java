package modules.Service36.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service36Controller {
    @Autowired
    private Service38Client service38Client;

    @Autowired
    private Service40Client service40Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service35Client service35Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service41Client service41Client;

    @Autowired
    private Service48Client service48Client;

    public Service36Controller() {
    }

    @GetMapping("service36/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service38Client.getNames());
        names.add(service40Client.getNames());
        names.add(service39Client.getNames());
        names.add(service35Client.getNames());
        names.add(service37Client.getNames());
        names.add(service47Client.getNames());
        names.add(service41Client.getNames());
        names.add(service48Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}