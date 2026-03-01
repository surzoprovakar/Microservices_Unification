package modules.Service23.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service23Controller {
    @Autowired
    private Service30Client service30Client;

    @Autowired
    private Service40Client service40Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service49Client service49Client;

    @Autowired
    private Service26Client service26Client;

    @Autowired
    private Service28Client service28Client;

    @Autowired
    private Service35Client service35Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service42Client service42Client;

    @Autowired
    private Service36Client service36Client;

    @Autowired
    private Service44Client service44Client;

    public Service23Controller() {
    }

    @GetMapping("service23/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service30Client.getNames());
        names.add(service40Client.getNames());
        names.add(service24Client.getNames());
        names.add(service49Client.getNames());
        names.add(service26Client.getNames());
        names.add(service28Client.getNames());
        names.add(service35Client.getNames());
        names.add(service47Client.getNames());
        names.add(service42Client.getNames());
        names.add(service36Client.getNames());
        names.add(service44Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}