package modules.Service33.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service33.Service33Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service33Controller {
    @Autowired
    Service33Client service33Client;

    @Autowired
    private Service34Client service34Client;

    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service40Client service40Client;

    @Autowired
    private Service49Client service49Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service35Client service35Client;

    @Autowired
    private Service41Client service41Client;

    @Autowired
    private Service42Client service42Client;

    @Autowired
    private Service36Client service36Client;

    @Autowired
    private Service44Client service44Client;

    public Service33Controller() {
    }

    @GetMapping("service33/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service33Client.getService34Names());
        names.add(service33Client.getService45Names());
        names.add(service33Client.getService40Names());
        names.add(service33Client.getService49Names());
        names.add(service33Client.getService43Names());
        names.add(service33Client.getService35Names());
        names.add(service33Client.getService41Names());
        names.add(service33Client.getService42Names());
        names.add(service33Client.getService36Names());
        names.add(service33Client.getService44Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}