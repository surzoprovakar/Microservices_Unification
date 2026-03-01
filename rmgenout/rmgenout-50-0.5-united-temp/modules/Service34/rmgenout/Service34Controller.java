package modules.Service34.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service34Controller {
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
        names.add(service39Client.getNames());
        names.add(service28Client.getNames());
        names.add(service37Client.getNames());
        names.add(service47Client.getNames());
        names.add(service48Client.getNames());
        names.add(service36Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}