package modules.Service46.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service46.Service46Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service46Controller {
    @Autowired
    Service46Client service46Client;

    @Autowired
    private Service48Client service48Client;

    public Service46Controller() {
    }

    @GetMapping("service46/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service46Client.getService48Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}