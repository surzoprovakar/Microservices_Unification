package modules.Service32.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service32.Service32Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service32Controller {
    @Autowired
    Service32Client service32Client;

    @Autowired
    private Service40Client service40Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service41Client service41Client;

    @Autowired
    private Service48Client service48Client;

    @Autowired
    private Service36Client service36Client;

    @Autowired
    private Service44Client service44Client;

    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service46Client service46Client;

    @Autowired
    private Service33Client service33Client;

    @Autowired
    private Service42Client service42Client;

    public Service32Controller() {
    }

    @GetMapping("service32/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service32Client.getService40Names());
        names.add(service32Client.getService39Names());
        names.add(service32Client.getService43Names());
        names.add(service32Client.getService37Names());
        names.add(service32Client.getService47Names());
        names.add(service32Client.getService41Names());
        names.add(service32Client.getService48Names());
        names.add(service32Client.getService36Names());
        names.add(service32Client.getService44Names());
        names.add(service32Client.getService45Names());
        names.add(service32Client.getService46Names());
        names.add(service32Client.getService33Names());
        names.add(service32Client.getService42Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}