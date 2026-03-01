package modules.Service7.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service7Controller {
    @Autowired
    private Service40Client service40Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service26Client service26Client;

    @Autowired
    private Service28Client service28Client;

    @Autowired
    private Service15Client service15Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service41Client service41Client;

    @Autowired
    private Service48Client service48Client;

    @Autowired
    private Service36Client service36Client;

    @Autowired
    private Service6Client service6Client;

    @Autowired
    private Service34Client service34Client;

    @Autowired
    private Service32Client service32Client;

    @Autowired
    private Service27Client service27Client;

    @Autowired
    private Service18Client service18Client;

    @Autowired
    private Service30Client service30Client;

    @Autowired
    private Service14Client service14Client;

    @Autowired
    private Service20Client service20Client;

    @Autowired
    private Service21Client service21Client;

    @Autowired
    private Service46Client service46Client;

    @Autowired
    private Service42Client service42Client;

    @Autowired
    private Service17Client service17Client;

    public Service7Controller() {
    }

    @GetMapping("service7/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service40Client.getNames());
        names.add(service24Client.getNames());
        names.add(service26Client.getNames());
        names.add(service28Client.getNames());
        names.add(service15Client.getNames());
        names.add(service43Client.getNames());
        names.add(service41Client.getNames());
        names.add(service48Client.getNames());
        names.add(service36Client.getNames());
        names.add(service6Client.getNames());
        names.add(service34Client.getNames());
        names.add(service32Client.getNames());
        names.add(service27Client.getNames());
        names.add(service18Client.getNames());
        names.add(service30Client.getNames());
        names.add(service14Client.getNames());
        names.add(service20Client.getNames());
        names.add(service21Client.getNames());
        names.add(service46Client.getNames());
        names.add(service42Client.getNames());
        names.add(service17Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}