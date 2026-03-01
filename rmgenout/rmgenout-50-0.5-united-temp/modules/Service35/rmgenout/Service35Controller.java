package modules.Service35.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service35Controller {
    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service40Client service40Client;

    @Autowired
    private Service46Client service46Client;

    @Autowired
    private Service44Client service44Client;

    public Service35Controller() {
    }

    @GetMapping("service35/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service45Client.getNames());
        names.add(service40Client.getNames());
        names.add(service46Client.getNames());
        names.add(service44Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}