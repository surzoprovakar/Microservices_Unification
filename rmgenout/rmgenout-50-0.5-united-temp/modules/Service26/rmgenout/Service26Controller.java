package modules.Service26.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service26Controller {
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
        names.add(service45Client.getNames());
        names.add(service39Client.getNames());
        names.add(service28Client.getNames());
        names.add(service46Client.getNames());
        names.add(service37Client.getNames());
        names.add(service31Client.getNames());
        names.add(service48Client.getNames());
        names.add(service36Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}