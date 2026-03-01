package modules.Service36.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service36.Service36Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service36Controller {
    @Autowired
    Service36Client service36Client;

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
        names.add(service36Client.getService38Names());
        names.add(service36Client.getService40Names());
        names.add(service36Client.getService39Names());
        names.add(service36Client.getService35Names());
        names.add(service36Client.getService37Names());
        names.add(service36Client.getService47Names());
        names.add(service36Client.getService41Names());
        names.add(service36Client.getService48Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}