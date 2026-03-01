package modules.Service39.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service39.Service39Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service39Controller {
    @Autowired
    Service39Client service39Client;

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
        names.add(service39Client.getService49Names());
        names.add(service39Client.getService46Names());
        names.add(service39Client.getService48Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}