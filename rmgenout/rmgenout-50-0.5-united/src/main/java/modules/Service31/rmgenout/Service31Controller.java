package modules.Service31.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service31.Service31Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service31Controller {
    @Autowired
    Service31Client service31Client;

    @Autowired
    private Service34Client service34Client;

    @Autowired
    private Service32Client service32Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service42Client service42Client;

    @Autowired
    private Service48Client service48Client;

    @Autowired
    private Service36Client service36Client;

    public Service31Controller() {
    }

    @GetMapping("service31/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service31Client.getService34Names());
        names.add(service31Client.getService32Names());
        names.add(service31Client.getService37Names());
        names.add(service31Client.getService42Names());
        names.add(service31Client.getService48Names());
        names.add(service31Client.getService36Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}