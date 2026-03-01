package modules.Service20.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service20Controller {
    @Autowired
    private Service25Client service25Client;

    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service38Client service38Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service49Client service49Client;

    @Autowired
    private Service26Client service26Client;

    @Autowired
    private Service22Client service22Client;

    @Autowired
    private Service29Client service29Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service42Client service42Client;

    @Autowired
    private Service44Client service44Client;

    public Service20Controller() {
    }

    @GetMapping("service20/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service25Client.getNames());
        names.add(service45Client.getNames());
        names.add(service38Client.getNames());
        names.add(service39Client.getNames());
        names.add(service49Client.getNames());
        names.add(service26Client.getNames());
        names.add(service22Client.getNames());
        names.add(service29Client.getNames());
        names.add(service37Client.getNames());
        names.add(service42Client.getNames());
        names.add(service44Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}