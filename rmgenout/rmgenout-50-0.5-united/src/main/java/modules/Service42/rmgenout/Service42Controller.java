package modules.Service42.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service42.Service42Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service42Controller {
    @Autowired
    Service42Client service42Client;

    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service38Client service38Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service46Client service46Client;

    @Autowired
    private Service44Client service44Client;

    public Service42Controller() {
    }

    @GetMapping("service42/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service42Client.getService45Names());
        names.add(service42Client.getService38Names());
        names.add(service42Client.getService43Names());
        names.add(service42Client.getService46Names());
        names.add(service42Client.getService44Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}