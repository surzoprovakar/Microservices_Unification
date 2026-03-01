package modules.Service38.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service38.Service38Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service38Controller {
    @Autowired
    Service38Client service38Client;

    @Autowired
    private Service40Client service40Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service48Client service48Client;

    @Autowired
    private Service44Client service44Client;

    public Service38Controller() {
    }

    @GetMapping("service38/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service38Client.getService40Names());
        names.add(service38Client.getService39Names());
        names.add(service38Client.getService43Names());
        names.add(service38Client.getService48Names());
        names.add(service38Client.getService44Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}