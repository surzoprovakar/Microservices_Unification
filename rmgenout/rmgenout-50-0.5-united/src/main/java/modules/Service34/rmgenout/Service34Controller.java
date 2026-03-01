package modules.Service34.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service34.Service34Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service34Controller {
    @Autowired
    Service34Client service34Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service28Client service28Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service48Client service48Client;

    @Autowired
    private Service36Client service36Client;

    public Service34Controller() {
    }

    @GetMapping("service34/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service34Client.getService39Names());
        names.add(service34Client.getService28Names());
        names.add(service34Client.getService37Names());
        names.add(service34Client.getService47Names());
        names.add(service34Client.getService48Names());
        names.add(service34Client.getService36Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}