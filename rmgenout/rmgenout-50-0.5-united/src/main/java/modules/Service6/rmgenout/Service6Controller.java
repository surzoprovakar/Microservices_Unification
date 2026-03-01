package modules.Service6.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service6.Service6Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service6Controller {
    @Autowired
    Service6Client service6Client;

    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service49Client service49Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service16Client service16Client;

    @Autowired
    private Service41Client service41Client;

    @Autowired
    private Service48Client service48Client;

    @Autowired
    private Service44Client service44Client;

    @Autowired
    private Service34Client service34Client;

    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service11Client service11Client;

    @Autowired
    private Service27Client service27Client;

    @Autowired
    private Service18Client service18Client;

    @Autowired
    private Service30Client service30Client;

    @Autowired
    private Service20Client service20Client;

    @Autowired
    private Service21Client service21Client;

    @Autowired
    private Service46Client service46Client;

    @Autowired
    private Service29Client service29Client;

    @Autowired
    private Service13Client service13Client;

    @Autowired
    private Service31Client service31Client;

    @Autowired
    private Service42Client service42Client;

    @Autowired
    private Service17Client service17Client;

    public Service6Controller() {
    }

    @GetMapping("service6/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service6Client.getService19Names());
        names.add(service6Client.getService49Names());
        names.add(service6Client.getService43Names());
        names.add(service6Client.getService16Names());
        names.add(service6Client.getService41Names());
        names.add(service6Client.getService48Names());
        names.add(service6Client.getService44Names());
        names.add(service6Client.getService34Names());
        names.add(service6Client.getService45Names());
        names.add(service6Client.getService11Names());
        names.add(service6Client.getService27Names());
        names.add(service6Client.getService18Names());
        names.add(service6Client.getService30Names());
        names.add(service6Client.getService20Names());
        names.add(service6Client.getService21Names());
        names.add(service6Client.getService46Names());
        names.add(service6Client.getService29Names());
        names.add(service6Client.getService13Names());
        names.add(service6Client.getService31Names());
        names.add(service6Client.getService42Names());
        names.add(service6Client.getService17Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}