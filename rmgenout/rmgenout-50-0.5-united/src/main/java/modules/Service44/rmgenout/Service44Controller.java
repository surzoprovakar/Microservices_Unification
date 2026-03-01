package modules.Service44.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service44.Service44Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service44Controller {
    @Autowired
    Service44Client service44Client;

    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service49Client service49Client;

    public Service44Controller() {
    }

    @GetMapping("service44/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service44Client.getService45Names());
        names.add(service44Client.getService39Names());
        names.add(service44Client.getService49Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}