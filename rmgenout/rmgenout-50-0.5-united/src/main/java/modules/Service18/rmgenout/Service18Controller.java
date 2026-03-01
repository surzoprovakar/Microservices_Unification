package modules.Service18.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service18.Service18Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service18Controller {
    @Autowired
    Service18Client service18Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service26Client service26Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service16Client service16Client;

    @Autowired
    private Service36Client service36Client;

    @Autowired
    private Service44Client service44Client;

    @Autowired
    private Service34Client service34Client;

    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service30Client service30Client;

    @Autowired
    private Service22Client service22Client;

    @Autowired
    private Service46Client service46Client;

    @Autowired
    private Service35Client service35Client;

    @Autowired
    private Service13Client service13Client;

    public Service18Controller() {
    }

    @GetMapping("service18/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service18Client.getService24Names());
        names.add(service18Client.getService39Names());
        names.add(service18Client.getService26Names());
        names.add(service18Client.getService43Names());
        names.add(service18Client.getService37Names());
        names.add(service18Client.getService47Names());
        names.add(service18Client.getService16Names());
        names.add(service18Client.getService36Names());
        names.add(service18Client.getService44Names());
        names.add(service18Client.getService34Names());
        names.add(service18Client.getService45Names());
        names.add(service18Client.getService30Names());
        names.add(service18Client.getService22Names());
        names.add(service18Client.getService46Names());
        names.add(service18Client.getService35Names());
        names.add(service18Client.getService13Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}