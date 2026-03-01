package modules.Service35.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service35.Service35Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service35Controller {
    @Autowired
    Service35Client service35Client;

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
        names.add(service35Client.getService45Names());
        names.add(service35Client.getService40Names());
        names.add(service35Client.getService46Names());
        names.add(service35Client.getService44Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}