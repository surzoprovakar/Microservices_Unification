package modules.Service7.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service7.Service7Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service7Controller {
    @Autowired
    Service7Client service7Client;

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
        names.add(service7Client.getService40Names());
        names.add(service7Client.getService24Names());
        names.add(service7Client.getService26Names());
        names.add(service7Client.getService28Names());
        names.add(service7Client.getService15Names());
        names.add(service7Client.getService43Names());
        names.add(service7Client.getService41Names());
        names.add(service7Client.getService48Names());
        names.add(service7Client.getService36Names());
        names.add(service7Client.getService6Names());
        names.add(service7Client.getService34Names());
        names.add(service7Client.getService32Names());
        names.add(service7Client.getService27Names());
        names.add(service7Client.getService18Names());
        names.add(service7Client.getService30Names());
        names.add(service7Client.getService14Names());
        names.add(service7Client.getService20Names());
        names.add(service7Client.getService21Names());
        names.add(service7Client.getService46Names());
        names.add(service7Client.getService42Names());
        names.add(service7Client.getService17Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}