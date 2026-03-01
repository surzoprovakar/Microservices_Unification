package modules.Service39.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service39Controller {
    @Autowired
    private Service49Client service49Client;

    @Autowired
    private Service46Client service46Client;

    @Autowired
    private Service48Client service48Client;

    public Service39Controller() {
    }

    @GetMapping("service39/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service49Client.getNames());
        names.add(service46Client.getNames());
        names.add(service48Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}