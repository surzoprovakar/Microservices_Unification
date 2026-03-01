package modules.Service0.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service0.Service0Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service0Controller {
    @Autowired
    Service0Client service0Client;

    @Autowired
    private Service25Client service25Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service49Client service49Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service41Client service41Client;

    @Autowired
    private Service48Client service48Client;

    @Autowired
    private Service6Client service6Client;

    @Autowired
    private Service7Client service7Client;

    @Autowired
    private Service8Client service8Client;

    @Autowired
    private Service44Client service44Client;

    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service32Client service32Client;

    @Autowired
    private Service18Client service18Client;

    @Autowired
    private Service20Client service20Client;

    @Autowired
    private Service21Client service21Client;

    @Autowired
    private Service46Client service46Client;

    @Autowired
    private Service33Client service33Client;

    @Autowired
    private Service35Client service35Client;

    @Autowired
    private Service23Client service23Client;

    @Autowired
    private Service4Client service4Client;

    @Autowired
    private Service31Client service31Client;

    @Autowired
    private Service17Client service17Client;

    public Service0Controller() {
    }

    @GetMapping("service0/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service0Client.getService25Names());
        names.add(service0Client.getService24Names());
        names.add(service0Client.getService49Names());
        names.add(service0Client.getService43Names());
        names.add(service0Client.getService47Names());
        names.add(service0Client.getService41Names());
        names.add(service0Client.getService48Names());
        names.add(service0Client.getService6Names());
        names.add(service0Client.getService7Names());
        names.add(service0Client.getService8Names());
        names.add(service0Client.getService44Names());
        names.add(service0Client.getService45Names());
        names.add(service0Client.getService32Names());
        names.add(service0Client.getService18Names());
        names.add(service0Client.getService20Names());
        names.add(service0Client.getService21Names());
        names.add(service0Client.getService46Names());
        names.add(service0Client.getService33Names());
        names.add(service0Client.getService35Names());
        names.add(service0Client.getService23Names());
        names.add(service0Client.getService4Names());
        names.add(service0Client.getService31Names());
        names.add(service0Client.getService17Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}