package modules.Service43.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service43.Service43Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service43Controller {
    @Autowired
    Service43Client service43Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service46Client service46Client;

    @Autowired
    private Service35Client service35Client;

    public Service43Controller() {
    }

    @GetMapping("service43/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service43Client.getService39Names());
        names.add(service43Client.getService46Names());
        names.add(service43Client.getService35Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}