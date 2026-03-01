package modules.Service6.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service6Controller {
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
        names.add(service19Client.getNames());
        names.add(service49Client.getNames());
        names.add(service43Client.getNames());
        names.add(service16Client.getNames());
        names.add(service41Client.getNames());
        names.add(service48Client.getNames());
        names.add(service44Client.getNames());
        names.add(service34Client.getNames());
        names.add(service45Client.getNames());
        names.add(service11Client.getNames());
        names.add(service27Client.getNames());
        names.add(service18Client.getNames());
        names.add(service30Client.getNames());
        names.add(service20Client.getNames());
        names.add(service21Client.getNames());
        names.add(service46Client.getNames());
        names.add(service29Client.getNames());
        names.add(service13Client.getNames());
        names.add(service31Client.getNames());
        names.add(service42Client.getNames());
        names.add(service17Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}