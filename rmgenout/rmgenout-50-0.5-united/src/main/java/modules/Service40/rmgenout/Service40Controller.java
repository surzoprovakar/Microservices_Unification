package modules.Service40.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service40.Service40Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service40Controller {
    @Autowired
    Service40Client service40Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service41Client service41Client;

    @Autowired
    private Service44Client service44Client;

    public Service40Controller() {
    }

    @GetMapping("service40/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service40Client.getService39Names());
        names.add(service40Client.getService41Names());
        names.add(service40Client.getService44Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}