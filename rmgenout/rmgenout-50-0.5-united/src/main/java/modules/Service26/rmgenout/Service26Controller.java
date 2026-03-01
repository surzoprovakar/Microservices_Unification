package modules.Service26.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service26.Service26Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service26Controller {
    @Autowired
    Service26Client service26Client;

    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service28Client service28Client;

    @Autowired
    private Service46Client service46Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service31Client service31Client;

    @Autowired
    private Service48Client service48Client;

    @Autowired
    private Service36Client service36Client;

    public Service26Controller() {
    }

    @GetMapping("service26/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service26Client.getService45Names());
        names.add(service26Client.getService39Names());
        names.add(service26Client.getService28Names());
        names.add(service26Client.getService46Names());
        names.add(service26Client.getService37Names());
        names.add(service26Client.getService31Names());
        names.add(service26Client.getService48Names());
        names.add(service26Client.getService36Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}