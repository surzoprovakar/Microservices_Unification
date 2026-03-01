package modules.Service11.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service11.Service11Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service11Controller {
    @Autowired
    Service11Client service11Client;

    @Autowired
    private Service38Client service38Client;

    @Autowired
    private Service40Client service40Client;

    @Autowired
    private Service28Client service28Client;

    @Autowired
    private Service15Client service15Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service48Client service48Client;

    @Autowired
    private Service44Client service44Client;

    @Autowired
    private Service32Client service32Client;

    @Autowired
    private Service18Client service18Client;

    @Autowired
    private Service20Client service20Client;

    @Autowired
    private Service21Client service21Client;

    @Autowired
    private Service35Client service35Client;

    @Autowired
    private Service31Client service31Client;

    @Autowired
    private Service42Client service42Client;

    @Autowired
    private Service17Client service17Client;

    public Service11Controller() {
    }

    @GetMapping("service11/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service11Client.getService38Names());
        names.add(service11Client.getService40Names());
        names.add(service11Client.getService28Names());
        names.add(service11Client.getService15Names());
        names.add(service11Client.getService43Names());
        names.add(service11Client.getService37Names());
        names.add(service11Client.getService48Names());
        names.add(service11Client.getService44Names());
        names.add(service11Client.getService32Names());
        names.add(service11Client.getService18Names());
        names.add(service11Client.getService20Names());
        names.add(service11Client.getService21Names());
        names.add(service11Client.getService35Names());
        names.add(service11Client.getService31Names());
        names.add(service11Client.getService42Names());
        names.add(service11Client.getService17Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}