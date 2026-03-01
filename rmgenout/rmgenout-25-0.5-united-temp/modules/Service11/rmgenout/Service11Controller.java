package modules.Service11.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service11Controller {
    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service12Client service12Client;

    @Autowired
    private Service18Client service18Client;

    @Autowired
    private Service21Client service21Client;

    @Autowired
    private Service22Client service22Client;

    @Autowired
    private Service13Client service13Client;

    @Autowired
    private Service23Client service23Client;

    public Service11Controller() {
    }

    @GetMapping("service11/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service19Client.getNames());
        names.add(service12Client.getNames());
        names.add(service18Client.getNames());
        names.add(service21Client.getNames());
        names.add(service22Client.getNames());
        names.add(service13Client.getNames());
        names.add(service23Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}