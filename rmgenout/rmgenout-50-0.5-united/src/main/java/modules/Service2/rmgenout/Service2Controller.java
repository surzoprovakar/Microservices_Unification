package modules.Service2.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service2.Service2Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service2Controller {
    @Autowired
    Service2Client service2Client;

    @Autowired
    private Service38Client service38Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service44Client service44Client;

    @Autowired
    private Service34Client service34Client;

    @Autowired
    private Service30Client service30Client;

    @Autowired
    private Service21Client service21Client;

    @Autowired
    private Service10Client service10Client;

    @Autowired
    private Service40Client service40Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service26Client service26Client;

    @Autowired
    private Service28Client service28Client;

    @Autowired
    private Service1Client service1Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service16Client service16Client;

    @Autowired
    private Service0Client service0Client;

    @Autowired
    private Service48Client service48Client;

    @Autowired
    private Service7Client service7Client;

    @Autowired
    private Service12Client service12Client;

    @Autowired
    private Service11Client service11Client;

    @Autowired
    private Service32Client service32Client;

    @Autowired
    private Service27Client service27Client;

    @Autowired
    private Service18Client service18Client;

    @Autowired
    private Service14Client service14Client;

    @Autowired
    private Service22Client service22Client;

    @Autowired
    private Service29Client service29Client;

    @Autowired
    private Service33Client service33Client;

    @Autowired
    private Service13Client service13Client;

    @Autowired
    private Service42Client service42Client;

    @Autowired
    private Service17Client service17Client;

    public Service2Controller() {
    }

    @GetMapping("service2/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service2Client.getService38Names());
        names.add(service2Client.getService24Names());
        names.add(service2Client.getService44Names());
        names.add(service2Client.getService34Names());
        names.add(service2Client.getService30Names());
        names.add(service2Client.getService21Names());
        names.add(service2Client.getService10Names());
        names.add(service2Client.getService40Names());
        names.add(service2Client.getService39Names());
        names.add(service2Client.getService26Names());
        names.add(service2Client.getService28Names());
        names.add(service2Client.getService1Names());
        names.add(service2Client.getService43Names());
        names.add(service2Client.getService47Names());
        names.add(service2Client.getService16Names());
        names.add(service2Client.getService0Names());
        names.add(service2Client.getService48Names());
        names.add(service2Client.getService7Names());
        names.add(service2Client.getService12Names());
        names.add(service2Client.getService11Names());
        names.add(service2Client.getService32Names());
        names.add(service2Client.getService27Names());
        names.add(service2Client.getService18Names());
        names.add(service2Client.getService14Names());
        names.add(service2Client.getService22Names());
        names.add(service2Client.getService29Names());
        names.add(service2Client.getService33Names());
        names.add(service2Client.getService13Names());
        names.add(service2Client.getService42Names());
        names.add(service2Client.getService17Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}