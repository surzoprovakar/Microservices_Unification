package modules.Service41.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service41.Service41Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service41Controller {
    @Autowired
    Service41Client service41Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service49Client service49Client;

    @Autowired
    private Service46Client service46Client;

    @Autowired
    private Service48Client service48Client;

    @Autowired
    private Service44Client service44Client;

    public Service41Controller() {
    }

    @GetMapping("service41/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service41Client.getService39Names());
        names.add(service41Client.getService49Names());
        names.add(service41Client.getService46Names());
        names.add(service41Client.getService48Names());
        names.add(service41Client.getService44Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}