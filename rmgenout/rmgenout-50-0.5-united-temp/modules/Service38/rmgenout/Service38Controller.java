package modules.Service38.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service38Controller {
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
        names.add(service40Client.getNames());
        names.add(service39Client.getNames());
        names.add(service43Client.getNames());
        names.add(service48Client.getNames());
        names.add(service44Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}